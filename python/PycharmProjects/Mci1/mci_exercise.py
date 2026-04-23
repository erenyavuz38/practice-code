with open("notlar.txt","w") as f:
    f.write("Merhaba\n")
    f.write("Bu dosyaya yazdim!\n")
with open("notlar.txt","a") as f:
    f.write("Bu satir eklendi\n")

with open("notlar.txt","r") as f:
    icerik = f.read()
    print(icerik)


with open("data.csv","w") as f:
    f.write("Isim,Yas,Sehir\n")
    f.write("Eren,24,Essen\n")
    f.write("Anna,21,Duisburg\n")

    kisiler = [
        ["Eren", 22, "Duisburg"],
        ["Anna", 24, "Essen"],
        ["Max", 20, "Berlin"],
    ]

    with open("data.csv", "w") as f:
        f.write("Isim,Yas,Sehir\n")
        for kisi in kisiler:
            f.write(str(kisi[0]) + "," + str(kisi[1]) + "," +
                    str(kisi[2]) + "\n")      