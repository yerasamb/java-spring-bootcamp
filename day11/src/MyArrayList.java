import java.util.Arrays;
import java.util.Objects;

public class MyArrayList {
    private String[] data = new String[4];
    private int size = 0;


    private void grow(){
        String[] newData = Arrays.copyOf(data, (int) ( data.length * 1.5));
        data = newData;
    }
    public void add(String value){
        if(size == data.length){
            grow();
        }
        data[size ] = value;
        size++;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size ) {
            throw new IndexOutOfBoundsException("Индекс " + index + ", размер " + size);
        }
    }

    //потому что get(i) это просто data[i] мы просто берем элемент а не изменяем массив поэтому O(1)
    // а remove(i) нужно вдвигать все элементы массива поэтому O(n)
    public String get(int index){
       checkIndex(index);
       return data[index];
    }

    public void set(int index, String value){
        checkIndex(index);
        data[index] = value;
    }

    //потому что get(i) это просто data[i] мы просто берем элемент а не изменяем массив поэтому O(1)
    // а remove(i) нужно вдвигать все элементы массива поэтому O(n)
    public String remove(int index){
        checkIndex(index);
        String removed = data[index];
        for(int i = index; i < data.length - 1 ; i++){
            data[i] = data[i+1];
        }
        size--;
        // Обнуляем ячейку: иначе массив держит ссылку на удалённый объект,
        // и сборщик мусора (GC) не сможет его освободить — утечка памяти.
        data[size] = null;
        return removed;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean contains(String value){
        for(int i = 0; i < size;i++){
            if(Objects.equals(data[i],value)){
                return true;
            }
        }
        return false;
    }

    public int capacity(){
        return data.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[i]);
            if (i < size -1) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}
