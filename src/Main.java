void main(){
    ders matematik =new ders ("Murat Aslan","30 soru çözüm",55,100);
    ders edebiyat = new ders ("Mustafa Tekin","kelimelerin anlamlarını yazma",74,100);
    ders almancakonuşma = new ders("Hakan Kardaş","poster yap",83,100);
    ders almancagrammer = new ders("Esin Derya Kırsoy","kitaptan çöz",65,100);
    ders almancaokuma = new ders("Fatmagül Yavaş","5 kere yazma",90,100);
    ders almancayazma = new ders("Yeliz Yıldırım Güllü","kitaptan",90,100);
    ders beden = new ders("Bülent Sekman","yok",100,100);
    ders bilişim = new ders("Özgür Demir","listeleri ezberle",90,100);
    ders müzik = new ders("Aysel Çalışkan","yok",100,100);
    ders rehberlik = new ders("Mustafa Tekin","yok",100,100);
    ders ingilizce = new ders("Nermin Özbek","kelimelerin anlamlarını bul",65,100);
    day pazartesi = new day(ingilizce,ingilizce,almancaokuma,almancayazma,beden,beden,almancagrammer,almancagrammer);
    day sali = new day(almancayazma,almancayazma,edebiyat,matematik,almancaokuma,almancaokuma,almancagrammer,almancagrammer);
    day çarşamba = new day(ingilizce,ingilizce,müzik,müzik,rehberlik,almancagrammer,almancagrammer,edebiyat);
    day perşembe = new day(matematik,matematik,almancakonuşma,almancakonuşma,bilişim,bilişim,almancayazma,almancayazma);
    day cuma = new day(almancaokuma,almancaokuma,bilişim,bilişim,edebiyat,edebiyat,almancakonuşma,almancakonuşma);
    System.out.print(pazartesi);
    System.out.println(sali);
    System.out.println(çarşamba);
    System.out.println(perşembe);
    System.out.println(cuma);


}