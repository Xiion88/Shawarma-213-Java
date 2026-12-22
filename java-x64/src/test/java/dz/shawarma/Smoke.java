package dz.shawarma;
import java.nio.file.*;
import java.util.*;
public class Smoke {
 static void ok(boolean b,String m){if(!b)throw new AssertionError(m);System.out.println("OK "+m);}
 public static void main(String[] a)throws Exception{
  Path dir=Files.createTempDirectory("shawarma-java-test");
  try(Store s=new Store(dir.resolve("caisse.db"))){
   ok(s.products(false).size()==21,"21 produits");ok(s.products(false).stream().mapToLong(Store.Product::price).sum()==11300,"total catalogue 11300");
   s.createAdmin("test-Only-123".toCharArray());s.vendorName("Yacine");s.vendor();ok(s.actor().equals("Yacine"),"vendeur personnalisé");
   boolean denied=false;try{s.inventory();}catch(Exception e){denied=true;}ok(denied,"acces stock refusé vendeur");
   String id=s.active();s.qty(id,"M001","",1);s.qty(id,"M001","",1);s.qty(id,"M006","",1);s.qty(id,"M020","",1);s.qty(id,"M020","",1);ok(s.total(id)==1550,"panier 1550 DA");
   s.hold(id);ok(s.pending().size()==1,"attente");s.active();s.resume(id);var r=s.pay(id,2000);ok(r.total()==1550&&r.change()==450,"encaissement et monnaie");ok(s.pay(id,2000).number()==r.number()&&s.count()==1,"idempotence paiement");
   s.loginAdmin("test-Only-123".toCharArray());ok(s.journal("2000-01-01","2099-12-31","",0,20).size()==1,"journal");
   String p=s.purchase("Mohamed","01","P1",List.of(new Store.PurchaseLine("S02",4,5000,675)),2500,false);ok(s.inventory().stream().filter(x->x.id().equals("S02")).findFirst().get().qty()==20000,"bidons 20L");ok(s.purchases().getFirst().debt()==200,"crédit 200");s.settle(p,200,false);ok(s.purchases().getFirst().debt()==0,"règlement sans stock double");
   s.backup(dir.resolve("safe.db"),false);ok(Files.size(dir.resolve("safe.db"))>0,"sauvegarde");
   s.changeAdminPassword("test-Only-123".toCharArray(),"nouveau-123".toCharArray());s.vendor();boolean bad=false;try{s.loginAdmin("test-Only-123".toCharArray());}catch(Exception ex){bad=true;}ok(bad,"ancien mot de passe refusé");s.loginAdmin("nouveau-123".toCharArray());ok(s.isAdmin(),"nouveau mot de passe");
  }
  try(Store s=new Store(dir.resolve("caisse.db"))){ok(s.count()==1,"persistance");}
 }
}
