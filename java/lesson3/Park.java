package lesson3;

public class Park {
    public static class Info {

        private String attraction;
        private String openingHours;
        private String cost;

        public Info(String attraction, String openingHours, String cost) {
            this.attraction = attraction;
            this.openingHours = openingHours;
            this.cost = cost;
        }

        @Override
        public String toString() {
            return "Название товара: " + attraction + "\n" +
                    "Время работы: " + openingHours + "\n" +
                    "Стоимость: " + cost;
        }


        public static Park.Info attractions() {
            return new Info("Карусель", "10:00 - 20:00", "200 руб");
        }
    }
}
