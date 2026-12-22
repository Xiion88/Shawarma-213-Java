#!/usr/bin/env python3
"""Analyse facultative et strictement en lecture seule d'une sauvegarde Java.
Usage: python analyse.py sauvegarde.db
Ne jamais utiliser pour modifier une base active. Python n'est pas requis pour la caisse.
"""
import argparse, pathlib, sqlite3, csv, sys
p=argparse.ArgumentParser(description=__doc__);p.add_argument("backup",type=pathlib.Path);p.add_argument("--out",type=pathlib.Path);a=p.parse_args()
if not a.backup.is_file():sys.exit("Sauvegarde absente.")
with sqlite3.connect(a.backup.resolve().as_uri()+"?mode=ro",uri=True) as db:
    if db.execute("PRAGMA application_id").fetchone()[0]!=1397248310:sys.exit("Format hors SHAWARMA Java.")
    if db.execute("PRAGMA quick_check").fetchone()[0]!="ok":sys.exit("Sauvegarde invalide.")
    daily=db.execute("SELECT date(time),count(*),sum(total) FROM receipts GROUP BY date(time) ORDER BY date(time)").fetchall()
    top=db.execute("SELECT l.name,sum(l.qty),sum(l.qty*l.price) FROM lines l JOIN receipts r ON r.order_id=l.order_id GROUP BY l.product_id,l.name ORDER BY sum(l.qty) DESC").fetchall()
    print("Jour | Tickets | Ventes DA");print(*daily,sep="\n");print("\nProduit | Quantité | Ventes DA");print(*top,sep="\n")
    if a.out:
        a.out.parent.mkdir(parents=True,exist_ok=True)
        with a.out.open("x",encoding="utf-8-sig",newline="") as f:
            w=csv.writer(f,delimiter=";");w.writerow(["produit","quantite","ventes_DA"]);w.writerows(top)
