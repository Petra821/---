// public class CafeApp {
//     public static void main(String[] args) {
//         String[] names = {"Aiko", "Daichi", "Mika", "Souta"};
//         int[] dailyHours = {8, 2, 2, 7};
//         String[] roles = {"アルバイト", "アルバイト", "リーダー", "リーダー"};

//         System.out.println("【勤務時間評価システム】");

//         for (int i = 0; i < names.length; i++) {
//             String name = names[i];
//             int hours = dailyHours[i];
//             String role = roles[i];

//             System.out.print(name + "（" + role + "）： " + hours + "時間 → ");

//             if (hours < 3) {
//                 System.out.println("勤務時間が短めです。" + (role.equals("リーダー") ? "体調を気にかけましょう。" : "次回はもう少し頑張ろう！"));
//             } else if (hours > 7) {
//                 System.out.println("長時間勤務！" + (role.equals("リーダー") ? "頼りにしてます！" : "おつかれさま！"));
//             } else {
//                 switch (hours) {
//                     case 5:
//                         System.out.println("安定した働き方ですね。");
//                         break;
//                     case 6:
//                         System.out.println("少し多めに働いてくれました！");
//                         break;
//                     case 7:
//                         System.out.println("フル稼働！助かりました！");
//                         break;
//                     default:
//                         System.out.println("今日も1日お疲れさまでした！");
//                 }
//             }
//         }
//     }
// }



// public class CafeApp {
//     public static void main(String[] args) {
//         String[] names = {"Aiko", "Nana"};
//         int[] dailyHours = {5, -1}; // Nanaの勤務時間がマイナス（ミス）

//         for (int i = 0; i < names.length; i++) {
//             try {
//                 if (dailyHours[i] < 0) {
//                     throw new IllegalArgumentException("勤務時間が不正です：" + dailyHours[i]);                    
//                 }

//                 int salary = dailyHours[i] * 1000; // ← エラーにはならないけどおかしい
//                 System.out.println(names[i] + "： 給料 " + salary + "円");

//             } catch (IllegalArgumentException e) {
//                 System.out.println(names[i] + ": エラー発生 → " +  e.getMessage());
//             }
//         }
//     }
// }

// public class CafeApp {
//     public static void main(String[] args) {
//         try {
//             validateAge(15); // 年齢制限違反
//         } catch (IllegalArgumentException e) {
//             System.out.println("例外発生：" + e.getMessage());
//         }
//     }
    
//     public static void validateAge(int age) {
//         if (age < 18) {
//             throw new IllegalArgumentException("18歳未満の利用は禁止されています");
//         }
//         System.out.println("年齢認証成功");
//     }
// }

// public class CafeApp {
//     public static void main(String[] args) {
//         String[] names = {"Aiko", "Daichi", "Mika", "Souta"};
//         int[] dailyHours = {5, -1, 13}; // 不正、長すぎ、Soutaが消えた

//         for (int i = 0; i < names.length; i++) {
//             try {
//                 validateHours(dailyHours[i]);
//                 int salary = dailyHours[i] * 1000;
//                 System.out.println(names[i] + "： 給料 " + salary + "円");

//             } catch (IllegalArgumentException e) {
//                 System.out.println(names[i] + ": エラー → " + e.getMessage());
//             }
//         }
//     }

//     public static void validateHours(int hours) {
//         if (hours < 0) {
//             throw new IllegalArgumentException("勤務時間が負の値です： " + hours + "時間");
//         }
//         if (hours > 12) {
//             throw new IllegalArgumentException("勤務時間が長すぎます（上限12時間）：" + hours + "時間");            
//         }
//     }
// }
// ArrayIndexOutOfBoundsExceptionが発生する、Soutaの勤務時間を配列に入れるか、Soutaを削除するか
// どちらかを選ぶ



// public class Staff {
//     private String name;
//     private int hourlyWage;
//     private int workHours;
//     private String role; // アルバイト or リーダー

//     public Staff(String name, int hourlyWage, int workHours, String role) {
//         this.name = name;
//         this.hourlyWage = hourlyWage;
//         this.workHours = workHours;
//         this.role = role;
//     }

//     public int getSalary() {
//         int bonus = 0;
//         if (role.equals("リーダー")) {
//             bonus = 500; // リーダー手当
//         }
//         return (hourlyWage * workHours) + bonus;
//     }

//     public String getSummary() {
//         return name + "(" + role + ") :給料 " + getSalary() + "円";
//     }
// }

// public class CafeApp {
//     public static void main(String[] args) {
//         Staff[] staffList = {
//             new Staff("AIko", 1000, 5, "アルバイト"),
//             new Staff("Mika", 980, 4, "リーダー"),
//             new Staff("Daichi", 1050, 6, "アルバイト"),
//         };

//         System.out.println("【役職付き給料一覧】");

//         for (Staff s : staffList) {
//             System.out.println(s.getSummary());
//         }
//     }
// }
// 役職付き給料一覧を表示できるようにした


// public class CafeApp {
//     public static void main(String[] args) {
//         Staff[] staffList = {
//             new Staff("Aiko", 1000, 6 , 15, 0), // 15分遅刻
//             new Staff("Mika", 950, 5, 0, 30), // 30分早退
//             new Staff("Daichi", 1100, 4, 10, 20), // 10分遅刻、20分早退
//             new Staff("Souta", 1200, 8, 0, 0), // 定時
//         };

//         System.out.println("【実働時間と給料一覧】");

//         for (Staff s : staffList) {
//             System.out.println(s.getSummary());
//         }
//     }
// }

// public class Staff {
//     private String name;
//     private int hourlyWage;
//     private int workHours;
//     private int lateMinutes;
//     private int earlyLeaveMinutes;

//     public Staff(String name, int hourlyWage, int workHours, int lateMinutes, int earlyLeaveMinutes) {
//         this.name = name;
//         this.hourlyWage = hourlyWage;
//         this.workHours = workHours;
//         this.lateMinutes = lateMinutes;
//         this.earlyLeaveMinutes = earlyLeaveMinutes;
//     }

//     public double getAdjustedHours() {
//         int totalLostMinutes = lateMinutes + earlyLeaveMinutes;
//         double lostHours = totalLostMinutes / 60.0;
//         double adjustedHours = workHours - lostHours;
//         return Math.max(0, adjustedHours); // 実働時間は最低でも0
//     }
//     public int getSalary() {
//         return (int)(getAdjustedHours() * hourlyWage);
//     }
//     public String getSummary() {
//         return name + ":実働 " + String.format("%.2f", getAdjustedHours()) + "時間 → 給料 " + getSalary() +"円";
//     }
// }
// 実働時間を計算して、給料を表示するようにした


class Staff {
   private String name;
   private int hourlyWage;
   private int workHours;

   public Staff(String name, int hourlyWage, int workHours) {
       setName(name);
       setHourlyWage(hourlyWage);
       setWorkHours(workHours);
   }
// Getter
   public String getName() {
       return name;
   }

   public int getHourlyWage() {
       return hourlyWage;
   }

   public int getWorkHours() {
       return workHours;
   }

// Setter
   public void setName(String name) {
   if (name == null || name.isEmpty()) {
       throw new IllegalArgumentException("名前は空にできません！");
   }
   this.name = name;
   }

   public void setHourlyWage(int hourlyWage) {
   if (hourlyWage <= 0) {
       throw new IllegalArgumentException("時給は正の値である必要があります！");
   }
   this.hourlyWage = hourlyWage;
   }

   public void setWorkHours(int workHours) {
   if (workHours < 0) {
       throw new IllegalArgumentException("勤務時間は0以上である必要があります！");
   }
   this.workHours = workHours;
   }

   public int getSalary() {
       return hourlyWage * workHours;
   }

   public String getSummary() {
       return name + "：給料" + getSalary() + "円";
   }
}

public class CafeApp {
   public static void main(String[] args) {
       Staff s = new Staff("Mika", 950,5);
       System.out.println(s.getSummary());

       try {
           s.setHourlyWage(-100);
       } catch (IllegalArgumentException e) {
           System.out.println("設定エラー：" + e.getMessage());
       }
   }
}
