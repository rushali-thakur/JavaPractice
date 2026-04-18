import java.util.TreeSet;

public class TreeSetMethods {
    public static void main(String[] args){
        TreeSet<Integer> treeSet = new TreeSet<>();
        //1. Add()
        treeSet.add(30);
        treeSet.add(10);
        treeSet.add(20);
        treeSet.add(50);
        treeSet.add(90);
        treeSet.add(100);
        treeSet.add(60);
        treeSet.add(70);
        treeSet.add(80);
        System.out.println(treeSet);

        // 2. Remove()
        treeSet.remove(20);
        System.out.println(treeSet);

        //3. Contains()
        System.out.println(treeSet.contains(50));

        //4.Size()
        System.out.println(treeSet.size());

        //5. isEmpty()
        System.out.println(treeSet.isEmpty());

        /*//6. clear()
        treeSet.clear();
        System.out.println(treeSet);*/

        // 7. first() -- gives smallest no of set
        System.out.println(treeSet.first());

        //8. last() -- gives largest no of set
        System.out.println(treeSet.last());

        //9. higher() -- gives greater element than given no from set
        System.out.println(treeSet.higher(10));

        //10. lower() -- gives lower element than given no from set
        System.out.println(treeSet.lower(30));

        //11. ceiling() -- gives greater no than given no or equal from set(>=)
        System.out.println(treeSet.ceiling(40));

        //12. floor() -- gives smaller no than given no from list or gives equal no if exist (<=)
        System.out.println(treeSet.floor(20));

        //13. pollFirst() -- gives first element, and remove element from set
        System.out.println(treeSet.pollFirst());
        System.out.println(treeSet);

        //14. pollLast() -- gives last element, and remove element from set
        System.out.println(treeSet.pollLast());
        System.out.println(treeSet);

        //15. descendingSet() -- converts order into descending order
        System.out.println(treeSet.descendingSet());

        //16. subSet() -- range of element
        System.out.println(treeSet.subSet(60,90));

        //17. headSet() -- gives elements less than given element
        System.out.println(treeSet.headSet(60));

        //18. tailSet() -- gives element greater than given element
        System.out.println(treeSet.tailSet(60));




    }
}
