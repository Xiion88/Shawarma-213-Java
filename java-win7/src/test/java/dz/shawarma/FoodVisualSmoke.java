package dz.shawarma;
import javafx.application.*;
import javafx.animation.PauseTransition;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.util.Duration;
import java.nio.file.*;
public class FoodVisualSmoke {
 public static void main(String[] args)throws Exception{
  Path home=Files.createTempDirectory("shawarma-food-visual-");System.setProperty("user.home",home.toString());
  try(Store s=new Store(home.resolve(".shawarma213-java-test-win7/caisse.db"))){s.createAdmin("test-pass-123".toCharArray());}
  Platform.startup(()->{try{Stage stage=new Stage();new PosApp().start(stage);stage.setMaximized(false);stage.setWidth(1024);stage.setHeight(768);
  PauseTransition wait=new PauseTransition(Duration.millis(900));wait.setOnFinished(e->{try{
   Scene scene=stage.getScene();String[] cats={"Sandwichs & Tacos","Poutines","Box & Plats","Suppléments"};int[] counts={8,2,6,5};
   for(int i=0;i<cats.length;i++){String name=cats[i];Button b=(Button)scene.getRoot().lookupAll(".button").stream().filter(n->n instanceof Button x&&x.getText().equals(name)).findFirst().orElseThrow();b.fire();scene.getRoot().applyCss();scene.getRoot().layout();
    var cards=scene.getRoot().lookupAll(".product");if(cards.size()!=counts[i])throw new AssertionError(name+" expected "+counts[i]+" got "+cards.size());
    for(Node card:cards){ImageView photo=(ImageView)((VBox)card).getChildren().get(0);if(photo.getViewport()==null||photo.getImage()==null||photo.getImage().isError())throw new AssertionError("image atlas missing for "+name);}
    if(i==0){Button price=(Button)scene.getRoot().lookupAll(".price").stream().filter(z->z instanceof Button a&&a.getText().equals("350 DA")).findFirst().orElseThrow();price.fire();try(Store check=new Store(home.resolve(".shawarma213-java-test-win7/caisse.db"))){if(check.total(check.active())!=350)throw new AssertionError("prix bouton, panier devrait être 350 DA");}System.out.println("OK prix bouton, un seul ajout");}VisualSmoke.snap(scene,"target/food-category-"+i+".png");System.out.println("OK "+name+" "+cards.size()+" photos transparentes");
   }
   ToggleButton theme=(ToggleButton)scene.lookup(".theme-switch");theme.fire();if(!scene.getRoot().getStyleClass().contains("night"))throw new AssertionError("night toggle");theme.fire();if(scene.getRoot().getStyleClass().contains("night"))throw new AssertionError("day toggle");System.out.println("OK bouton lampe/lune");
   stage.hide();System.exit(0);
  }catch(Throwable x){x.printStackTrace();System.exit(1);}});wait.play();}catch(Throwable x){x.printStackTrace();System.exit(1);}});
 }
}
