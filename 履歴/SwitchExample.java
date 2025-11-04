public class SwitchExample {
    public static void main(String[] args) {
        /*
         int day = 3;
        String dayName = switch (day) {
            case 1 -> "月曜日";
            case 2 -> "火曜日";
            case 3 -> "水曜日";
            case 4 -> "木曜日";
            case 5 -> "金曜日";
            case 6 -> "土曜日";
            case 7 -> "日曜日";
            default -> "無効な曜日";
        };
        System.out.println(dayName);
        */
       
        String[][] rabbits = new String[2][3];
        rabbits[0][0] = "白ウサギ";
        rabbits[0][1] = "黒ウサギ";
        rabbits[0][2] = "赤ウサギ";
        rabbits[1][0] = "青ウサギ";
        rabbits[1][1] = "null";

            for (int i = 0; i<rabbits.length; i++) {
            for (int j = 0; j<rabbits[i].length; j++) {
                System.out.println(rabbits[i][j]);
            }
        }
        for (int i = 0; i < rabbits.length; i++) {
            for (int j = 0; j < rabbits[i].length; j++) {
                if (rabbits[i][j] == null) {
                    System.out.println("index " + i + ", " + j + " is null");
                } else if (rabbits[i][j].equals(null)) {
                    System.out.println("index " + i + ", " + j + " is \"null\"");
                }

                
            }
        }

    }
}
