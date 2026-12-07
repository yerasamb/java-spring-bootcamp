public class Main {
    public static void main(String[] args) {
        MyArrayList myArrayList = new MyArrayList();
        for(int i = 1;i<=10;i++){
            myArrayList.add(String.valueOf(i));
        }

        System.out.println(myArrayList.size());
        System.out.println(myArrayList.capacity());

        System.out.println(myArrayList);

        System.out.println(myArrayList.get(0));
        System.out.println(myArrayList.get(myArrayList.size() - 1));

        try{
            myArrayList.get(myArrayList.size());
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        try{
            myArrayList.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        myArrayList.set(2, "X");
        System.out.println(myArrayList);

        System.out.println(myArrayList.remove(0));
        System.out.println(myArrayList);

        System.out.println(myArrayList.remove(myArrayList.size()-1));
        System.out.println(myArrayList);

        System.out.println(myArrayList.contains("X"));
        System.out.println(myArrayList.contains("нет такого"));
        System.out.println(myArrayList.contains(null));

        MyArrayList myArrayList1 = new MyArrayList();
        System.out.println(myArrayList1.isEmpty());
        System.out.println(myArrayList1.size());
        System.out.println(myArrayList1);

    }
}


//потому что get(i) это просто data[i] мы просто берем элемент а не изменяем массив поэтому O(1)
// а remove(i) нужно вдвигать все элементы массива поэтому O(n)


//потому что у нас массив не изменяемый так что мы должны пополнять это null - ом