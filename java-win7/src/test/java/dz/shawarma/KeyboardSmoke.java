package dz.shawarma;
import javafx.application.*;
import javafx.animation.PauseTransition;
import javafx.event.Event;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.stage.*;
import javafx.util.Duration;
import java.nio.file.*;
import java.lang.reflect.*;
import java.util.*;
public class KeyboardSmoke{
 static void ok(boolean condition,String description){if(!condition)throw new AssertionError(description);System.out.println("OK "+description);}
 static void key(Scene sc,KeyCode code){key(sc,code,false);}
 static void key(Scene sc,KeyCode code,boolean shift){Node n=sc.getFocusOwner();if(n==null||n.getScene()!=sc)n=sc.getRoot();Event.fireEvent(n,new KeyEvent(KeyEvent.KEY_PRESSED,"","",code,shift,false,false,false));Event.fireEvent(n,new KeyEvent(KeyEvent.KEY_RELEASED,"","",code,shift,false,false,false));}
 static Button btn(Scene sc,String label){sc.getRoot().applyCss();sc.getRoot().layout();return (Button)sc.getRoot().lookupAll(".button").stream().filter(x->x instanceof Button b&&b.getText().equals(label)).findFirst().orElseThrow();}
 static DialogPane dialog(Stage stage){return (DialogPane)Window.getWindows().stream().filter(w->w!=stage&&w.isShowing()).map(w->w.getScene().getRoot()).filter(n->n instanceof DialogPane).findFirst().orElseThrow();}
 static void confirmDialog(Stage stage,boolean yes){Platform.runLater(()->{try{DialogPane d=dialog(stage);ButtonType button=d.getButtonTypes().stream().filter(t->yes?t.getButtonData()==ButtonBar.ButtonData.YES||t.getButtonData()==ButtonBar.ButtonData.OK_DONE:t.getButtonData()==ButtonBar.ButtonData.CANCEL_CLOSE||t.getButtonData()==ButtonBar.ButtonData.NO).findFirst().orElseThrow();((Button)d.lookupButton(button)).fire();}catch(Throwable t){t.printStackTrace();System.exit(1);}});}
 static String page(PosApp app)throws Exception{Field f=PosApp.class.getDeclaredField("page");f.setAccessible(true);return (String)f.get(app);}
 static Store store(PosApp app)throws Exception{Field f=PosApp.class.getDeclaredField("store");f.setAccessible(true);return (Store)f.get(app);}
 public static void main(String[]args)throws Exception{
  Path home=Files.createTempDirectory("shawarma-keyboard-test-");System.setProperty("user.home",home.toString());
  try(Store s=new Store(home.resolve(".shawarma213-java-test-win7/caisse.db"))){s.createAdmin("test-pass-123".toCharArray());}
  Platform.startup(()->{try{Stage stage=new Stage();PosApp app=new PosApp();app.start(stage);stage.setMaximized(false);stage.setWidth(1024);stage.setHeight(768);
   PauseTransition start=new PauseTransition(Duration.millis(900));start.setOnFinished(event->Platform.runLater(()->{try{
    Scene sc=stage.getScene();Store st=store(app);
    // Login only within disposable test database.
    st.loginAdmin("test-pass-123".toCharArray());key(sc,KeyCode.F1);ok(page(app).equals("Caisse"),"F1 Caisse");
    KeyCode[] keys={KeyCode.F2,KeyCode.F3,KeyCode.F4,KeyCode.F5,KeyCode.F6,KeyCode.F10};String[] pages={"Journal","Stock","Achats","Attente","Réglages","Bilan"};
    for(int i=0;i<keys.length;i++){key(sc,keys[i]);ok(page(app).equals(pages[i]),keys[i]+" "+pages[i]);}
    key(sc,KeyCode.F1);key(sc,KeyCode.F12);ok(sc.getRoot().getStyleClass().contains("night"),"F12 mode nuit");key(sc,KeyCode.F12);ok(!sc.getRoot().getStyleClass().contains("night"),"F12 mode clair");
    key(sc,KeyCode.F11);ok(stage.isFullScreen(),"F11 plein écran");key(sc,KeyCode.F11);ok(!stage.isFullScreen(),"F11 retour fenêtre");
    key(sc,KeyCode.F1);Button price=btn(sc,"350 DA");price.fire();ok(st.total(st.active())==350,"bouton prix");
    key(sc,KeyCode.F9);ok(st.pending().size()==1&&st.total(st.active())==0,"F9 mise en attente");
    key(sc,KeyCode.F5);ok(page(app).equals("Attente"),"F5 commandes en attente");
    key(sc,KeyCode.F1);btn(sc,"350 DA").fire();confirmDialog(stage,true);key(sc,KeyCode.F7);ok(st.total(st.active())==0,"F7 annulation confirmée");
    btn(sc,"350 DA").fire();Platform.runLater(()->{try{DialogPane d=dialog(stage);Button exact=(Button)d.lookupAll(".button").stream().filter(n->n instanceof Button b&&b.getText().equals("Montant exact")).findFirst().orElseThrow();exact.fire();ButtonType confirm=d.getButtonTypes().stream().filter(t->t.getButtonData()==ButtonBar.ButtonData.OK_DONE).findFirst().orElseThrow();((Button)d.lookupButton(confirm)).fire();}catch(Throwable t){t.printStackTrace();System.exit(1);}});
    key(sc,KeyCode.F8);ok(st.count()==1&&st.total(st.active())==0,"F8 encaissement 350 DA");
    // All sidebar icons are actual controls, not decoration.
    for(String p:new String[]{"Journal","Stock","Achats","Attente","Réglages","Bilan","Caisse"}){btn(sc,p).fire();ok(page(app).equals(p),"navigation icône "+p);}
    sc.getRoot().applyCss();sc.getRoot().layout();Node nav=sc.lookup("#nav-Caisse");nav.requestFocus();ok(sc.getFocusOwner()==nav,"focus icône Caisse");key(sc,KeyCode.DOWN);ok(sc.getFocusOwner()==sc.lookup("#nav-Journal"),"flèche bas");key(sc,KeyCode.UP);ok(sc.getFocusOwner()==nav,"flèche haut");
    key(sc,KeyCode.TAB);Node after=sc.getFocusOwner();ok(after!=null&&after!=nav,"Tab focus suivant");key(sc,KeyCode.TAB,true);ok(sc.getFocusOwner()==nav,"Shift+Tab focus précédent");
    key(sc,KeyCode.DOWN);key(sc,KeyCode.ENTER);ok(page(app).equals("Journal"),"Entrée active icône");
    key(sc,KeyCode.ESCAPE);ok(page(app).equals("Caisse"),"Échap retour Caisse");
    st.vendor();key(sc,KeyCode.F1);Platform.runLater(()->{try{DialogPane d=dialog(stage);((Button)d.lookupButton(ButtonType.OK)).fire();}catch(Throwable t){t.printStackTrace();System.exit(1);}});key(sc,KeyCode.F2);ok(page(app).equals("Caisse")&&!st.isAdmin(),"vendeur ne peut pas ouvrir Journal avec F2");
    System.out.println("OK 12 touches F, Tab, Shift+Tab, navigation, restrictions vendeur");stage.hide();System.exit(0);
   }catch(Throwable t){t.printStackTrace();System.exit(1);}}));start.play();
  }catch(Throwable t){t.printStackTrace();System.exit(1);}});
 }
}
