package Session13.LyThuyet;
//T là bất kì kiểu dữ liệu nào
public class Generic<T> {
    T obj;
    public Generic(T obj) {
        this.obj = obj;
    }
    public T get(){
        return obj;
    }
    public void set(T obj){
        this.obj = obj;
    }
}
