package dz.shawarma;
import javafx.application.*;
import javafx.animation.PauseTransition;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.image.*;
import javafx.stage.*;
import javafx.util.Duration;
import java.nio.file.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
public class VisualSmoke{
 static void snap(Scene scene,String file)throws Exception{WritableImage img=scene.snapshot(null);BufferedImage b=new BufferedImage((int)img.getWidth(),(int)img.getHeight(),BufferedImage.TYPE_INT_ARGB);for(int y=0;y<b.getHeight();y++)for(int x=0;x<b.getWidth();x++)b.setRGB(x,y,img.getPixelReader().getArgb(x,y));ImageIO.write(b,"png",Path.of(file).toFile());}
 public static void main(String[]args)throws Exception{Path home=Files.createTempDirectory("shawarma-visual-");System.setProperty("user.home",home.toString());try(Store s=new Store(home.resolve(".shawarma213-java-test-win7/caisse.db"))){s.createAdmin("test-pass-123".toCharArray());}
 Platform.startup(()->{try{Stage stage=new Stage();PosApp app=new PosApp();app.start(stage);stage.setMaximized(false);stage.setWidth(1024);stage.setHeight(768);PauseTransition wait=new PauseTransition(Duration.millis(900));wait.setOnFinished(e->{try{Scene scene=stage.getScene();snap(scene,"target/apercu-jour.png");var cards=scene.getRoot().lookupAll(".product");if(cards.size()!=8)throw new AssertionError("8 produits attendus, "+cards.size());Node card=cards.iterator().next();card.fireEvent(new MouseEvent(MouseEvent.MOUSE_CLICKED,10,10,10,10,MouseButton.PRIMARY,1,false,false,false,false,true,false,false,false,false,false,null));try(Store check=new Store(home.resolve(".shawarma213-java-test-win7/caisse.db"))){if(check.total(check.active())<=0)throw new AssertionError("clic non enregistré");}snap(scene,"target/apercu-ticket.png");scene.getRoot().fireEvent(new KeyEvent(KeyEvent.KEY_PRESSED,"","",KeyCode.F12,false,false,false,false));snap(scene,"target/apercu-nuit.png");var fs=PosApp.class.getDeclaredField("store");fs.setAccessible(true);Store admin=(Store)fs.get(app);admin.loginAdmin("test-pass-123".toCharArray());var show=PosApp.class.getDeclaredMethod("show",String.class);show.setAccessible(true);show.invoke(app,"Caisse");snap(scene,"target/apercu-admin.png");show.invoke(app,"Réglages");snap(scene,"target/apercu-reglages.png");show.invoke(app,"Stock");snap(scene,"target/apercu-stock.png");System.out.println("OK: interface JavaFX lancée, 8 cartes, clic produit enregistré, mode nuit et pages Admin/Réglages/Stock capturés.");stage.hide();System.exit(0);}catch(Throwable x){x.printStackTrace();System.exit(1);}});wait.play();}catch(Throwable x){x.printStackTrace();System.exit(1);}});
 }
}
