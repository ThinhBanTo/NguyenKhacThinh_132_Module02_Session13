package Session13.BaiTapTrenLop.AppSetting;

public class AppSetting<T> {
    private String settingName;
    private T value;

    public AppSetting(String settingName, T value) {
        this.settingName = settingName;
        this.value = value;
    }

    public void display(){
        System.out.println("Setting Name: " + settingName+" | Value: " + value);
    }
    public static void main(String[] args) {
        AppSetting<String> a1= new AppSetting<String>("Giao diện", (String) "Dark");
        a1.display();
        AppSetting<Integer> a2= new AppSetting<Integer>("Âm lượng hệ thống",80);
        a2.display();
        AppSetting<Boolean> a3= new AppSetting<Boolean>("Nhận thông báo đẩy",true);
        a3.display();
    }
}
