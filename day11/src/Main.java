public class Main {
    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();

        System.out.println("=== 1. add + grow ===");
        for (int i = 1; i <= 10; i++) {
            list.add(String.valueOf(i));
            System.out.println("add(\"" + i + "\") → size() = " + list.size()
                    + ", capacity() = " + list.capacity());
        }


        System.out.println("\n=== 2. toString ===");
        System.out.println("list = " + list);

        System.out.println("\n=== 3. get ===");
        System.out.println("get(0) = " + list.get(0));
        System.out.println("get(size()-1) = " + list.get(list.size() -1 ));

        System.out.println("\n=== 4–5. плохие индексы ===");
        try {
            list.get(list.size());
            System.out.println("get(size()) = выдал элемент (ОШИБКА: так быть не должно!)");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(size()) -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            list.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== 6. set ===");
        System.out.println("до:    " + list);
        list.set(2, "X");
        System.out.println("set(2, \"X\") → " + list);

        System.out.println("\n=== 7. remove(0) ===");
        System.out.println("remove(0) = " + list.remove(0) + " → " + list);

        System.out.println("\n=== 8. remove последнего ===");
        System.out.println("remove(size()-1) = " + list.remove(list.size()-1)+ " → " + list);

        System.out.println("\n=== 9. contains ===");
        System.out.println("contains(\"X\") = " + list.contains("X"));
        System.out.println("contains(\"нет такого\") = " + list.contains("нет такого"));
        System.out.println("contains(\"null\") = " + list.contains(null));

        System.out.println("\n=== 10. пустой список ===");
        MyArrayList empty = new MyArrayList();
        System.out.println("isEmpty() = " + empty.isEmpty());
        System.out.println("size = " + empty.size());
        System.out.println("toString = " + empty);
    }
}




//потому что у нас массив не изменяемый так что мы должны пополнять это null - ом