public class day {
        ders Ders1;
        ders Ders2;
        ders Ders3;
        ders Ders4;
        ders Ders5;
        ders Ders6;
        ders Ders7;
        ders Ders8;

        public day(ders Ders1, ders Ders2, ders Ders3, ders Ders4,
                   ders Ders5, ders Ders6, ders Ders7, ders Ders8) {

            this.Ders1 = Ders1;
            this.Ders2 = Ders2;
            this.Ders3 = Ders3;
            this.Ders4 = Ders4;
            this.Ders5 = Ders5;
            this.Ders6 = Ders6;
            this.Ders7 = Ders7;
            this.Ders8 = Ders8;
        }

        @Override
        public String toString() {
            return
                    Ders1 + "\n" +
                            Ders2 + "\n" +
                            Ders3 + "\n" +
                            Ders4 + "\n" +
                            Ders5 + "\n" +
                            Ders6 + "\n" +
                            Ders7 + "\n" +
                            Ders8 + "\n";
        }
    }


