import org.junit.*;

import static org.junit.Assert.*;
import java.util.ArrayList;

// import PA7.MyBST.MyBSTNode;

public class MyBSTTester {
    private MyBST<Integer, Integer> tree1;
    private MyBST<Integer, String> tree3;
    private MyBST<Integer, Integer> tree2;
    private MyBST<Integer, Integer> treeEmpty;

    @Before
    public void setUp(){
        tree1 = new MyBST<>();
        tree2 = new MyBST<>();
        tree3 = new MyBST<>();
        treeEmpty = new MyBST<>();
    }

    @Test
    public void testInsert(){
        // Key is null
        try{
            tree2.insert(null, 33);
            fail("Should have generated an exception");
        }
        catch(NullPointerException e){
            // pass
        }
        // root is null at now
        // ArrayList<MyBSTNode<Integet, Integer>> orderNow;
        // orderNow = tree1.inorder(); ///？？？

        // Insert into null
        assertNull("insert at root", tree1.insert(10, 666));
        assertNull("insert 5", tree1.insert(5, 100));
        assertNull("insert 15", tree1.insert(15, 300));
        assertNull("insert 3", tree1.insert(3, 333));
        assertNull("insert 7", tree1.insert(7, 777));
        assertNull("insert 12", tree1.insert(12, 121));
        assertNull("insert 18", tree1.insert(18, 181));

        assertEquals("root", Integer.valueOf(10), tree1.root.getKey());
        assertNull("root parent", tree1.root.getParent());
        assertEquals("root next left", Integer.valueOf(5), tree1.root.getLeft().getKey());
        assertEquals("root next right", Integer.valueOf(15), tree1.root.getRight().getKey());
        assertEquals("root next left nl", Integer.valueOf(3), tree1.root.getLeft().getLeft().getKey());
        assertEquals("root next left nr", Integer.valueOf(7), tree1.root.getLeft().getRight().getKey());
        assertEquals("root next right nl", Integer.valueOf(12), tree1.root.getRight().getLeft().getKey());
        assertEquals("root next right nr", Integer.valueOf(18), tree1.root.getRight().getRight().getKey());

        // insert existing key
        assertEquals("root next right value before", Integer.valueOf(300), tree1.root.getRight().getValue());
        assertEquals("insert 15 again", Integer.valueOf(300), tree1.insert(15, 151));
        assertEquals("root next right", Integer.valueOf(15), tree1.root.getRight().getKey());
        assertEquals("root next right value change", Integer.valueOf(151), tree1.root.getRight().getValue());
        // again
        assertEquals("insert 15 again", Integer.valueOf(151), tree1.insert(15, 555));
        assertEquals("root next right value change", Integer.valueOf(555), tree1.root.getRight().getValue());
        assertEquals("root before", Integer.valueOf(666), tree1.root.getValue());
        assertEquals("insert 10 again", Integer.valueOf(666), tree1.insert(10, 101));
        assertEquals("root after", Integer.valueOf(101), tree1.root.getValue());
        assertEquals("root next left nr before", Integer.valueOf(777), tree1.root.getLeft().getRight().getValue());
        assertEquals("insert 7 again", Integer.valueOf(777), tree1.insert(7, 707));
        assertEquals("root next left nr change", Integer.valueOf(707), tree1.root.getLeft().getRight().getValue());

        //// need to test whether the children rightly linked to parents
    }

    @Test
    public void testNodeSuccessor(){
        MyBST.MyBSTNode<Integer, String> cse20 = new MyBST.MyBSTNode<>(20, "Jones", null);
        MyBST.MyBSTNode<Integer, String> cse12 = new MyBST.MyBSTNode<>(12, "Haytham", cse20);
        MyBST.MyBSTNode<Integer, String> cse11 = new MyBST.MyBSTNode<>(11, "Joe", cse12);
        MyBST.MyBSTNode<Integer, String> cse15 = new MyBST.MyBSTNode<>(15, "gary", cse12 );
        MyBST.MyBSTNode<Integer, String> cse8 = new MyBST.MyBSTNode<>(8, "Gerald", cse11);
        MyBST.MyBSTNode<Integer, String> cse95 = new MyBST.MyBSTNode<>(95, "Paul", cse20);
        MyBST.MyBSTNode<Integer, String> cse30 = new MyBST.MyBSTNode<>(30, "Brian", cse95);
        MyBST.MyBSTNode<Integer, String> cse21 = new MyBST.MyBSTNode<>(21, "Jones", cse30);
        MyBST.MyBSTNode<Integer, String> cse120 = new MyBST.MyBSTNode<>(120, "Zhou", cse95);
        MyBST.MyBSTNode<Integer, String> cse105 = new MyBST.MyBSTNode<>(105, "Mia", cse120);
        MyBST.MyBSTNode<Integer, String> cse123 = new MyBST.MyBSTNode<>(123, "Alex", cse120);
        MyBST.MyBSTNode<Integer, String> cse100 = new MyBST.MyBSTNode<>(100, "Sander", cse105);
        MyBST.MyBSTNode<Integer, String> cse96 = new MyBST.MyBSTNode<>(96, "DNE", cse100);
        MyBST.MyBSTNode<Integer, String> cse101 = new MyBST.MyBSTNode<>(101, "Daniel Kane", cse100);
        cse20.setLeft(cse12);   cse20.setRight(cse95);
        cse12.setLeft(cse11);   cse12.setRight(cse15);
        cse95.setLeft(cse30);   cse95.setRight(cse120);
        cse11.setLeft(cse8);
        cse30.setLeft(cse21);
        cse120.setLeft(cse105); cse120.setRight(cse123);
        cse105.setLeft(cse100);
        cse100.setLeft(cse96);  cse100.setRight(cse101);
        tree3.insert(20, "Jones");
        tree3.insert(12, "Haytham");
        tree3.insert(11, "Joe");
        tree3.insert(15, "gary");
        tree3.insert(8, "Gerald");
        tree3.insert(95, "Paul");
        tree3.insert(30, "Brian");
        tree3.insert(21, "Jones");
        tree3.insert(120, "Zhou");
        tree3.insert(105, "Mia");
        tree3.insert(123, "Alex");
        tree3.insert(100, "Sander");
        tree3.insert(96, "DNE");
        tree3.insert(101, "Daniel Kane");
        assertEquals("suc of 8", cse11, tree3.successor(cse8));
        assertEquals("suc of 11", cse12, cse11.successor());
        assertEquals("suc of 12", cse15, cse12.successor());
        assertEquals("suc of 15", cse20, cse15.successor());
        assertEquals("suc of 20", cse21, cse20.successor());
        assertEquals("suc of 20", Integer.valueOf(21), tree3.root.successor().getKey());
        assertEquals("suc of 21", cse30, cse21.successor());
        assertEquals("suc of 30", cse95, cse30.successor());
        assertEquals("suc of 95", cse96, cse95.successor());
        assertEquals("suc of 96", cse100, cse96.successor());
        assertEquals("suc of 100", cse101, cse100.successor());
        assertEquals("suc of 101", cse105, cse101.successor());
        assertEquals("suc of 105", cse120, cse105.successor());
        assertEquals("suc of 120", cse123, cse120.successor());
        assertEquals("suc of 120", Integer.valueOf(123), tree3.successor(cse120).getKey());
        assertNull("suc of 123", cse123.successor());
    }

    @Test
    public void testSize(){
        tree3.insert(20, "Jones");
        tree3.insert(12, "Haytham");
        tree3.insert(11, "Joe");
        tree3.insert(15, "gary");
        tree3.insert(8, "Gerald");
        tree3.insert(95, "Paul");
        tree3.insert(30, "Brian");
        tree3.insert(21, "Jones");
        tree3.insert(120, "Zhou");
        tree3.insert(105, "Mia");
        tree3.insert(123, "Alex");
        tree3.insert(100, "Sander");
        tree3.insert(96, "DNE");
        tree3.insert(101, "Daniel Kane");
        assertEquals("size 1", 14, tree3.size);
//        tree3.remove(100);
//        assertEquals("size 2", 13, tree3.size);
    }
    @Test
    public void testSearch(){
        tree1.insert(10, 666);
        tree1.insert(5, 100);
        tree1.insert(15, 300);
        tree1.insert(3, 333);
        tree1.insert(7, 777);
        tree1.insert(12, 121);
        // Search exist
        assertEquals("search 1", Integer.valueOf(300), tree1.search(15));
        assertEquals("after search 1", Integer.valueOf(300), tree1.root.getRight().getValue());
        assertEquals("search 1", Integer.valueOf(333), tree1.search(3));
        assertEquals("after search 1", Integer.valueOf(100), tree1.root.getLeft().getValue());
        // search null
        assertNull("search 3", tree1.search(null));
        // non-exist
        assertNull("search 4", tree1.search(200));
        assertEquals("after search 4", Integer.valueOf(121), tree1.root.getRight().getLeft().getValue());
        assertNull("search 5", tree1.search(1));
        assertEquals("after search 5", Integer.valueOf(333), tree1.root.getLeft().getLeft().getValue());
    }

    @Test
    public void testRemove(){
        // Remove null
        assertNull("remove null", tree1.remove(null));
        // remove non-exist 1
        assertNull("remove non-exist", tree1.remove(100));
        tree1.insert(10, 666);
        tree1.insert(5, 100);
        tree1.insert(15, 300);
        tree1.insert(3, 333);
        tree1.insert(7, 777);
        tree1.insert(12, 121);
        tree1.insert(18, 181);
        tree1.insert(2, 222);
        tree1.insert(8, 888);
        tree1.insert(17, 171);
        tree1.insert(20, 202);
        // remove no leaf
        assertEquals("remove 1", Integer.valueOf(121), tree1.remove(12));
        assertEquals("after remove 1", Integer.valueOf(15), tree1.root.getRight().getKey());
        assertNull("after remove 1_2", tree1.root.getRight().getLeft());
        // remove only with left child
        assertEquals("remove 2", Integer.valueOf(333), tree1.remove(3));
        assertEquals("after remove 2", Integer.valueOf(5), tree1.root.getLeft().getKey());
        assertEquals("after remove 2_1", Integer.valueOf(2), tree1.root.getLeft().getLeft().getKey());
        assertNull("after remove 2_2", tree1.root.getLeft().getLeft().getLeft());
        assertNull("after remove 2 find 3", tree1.search(3));
        assertEquals("after remove 2_4", Integer.valueOf(5), tree1.root.getLeft().getLeft().successor().getKey());
        // remove only with right child
        assertEquals("remove 3", Integer.valueOf(777), tree1.remove(7));
        assertEquals("after remove 3", Integer.valueOf(5), tree1.root.getLeft().getKey());
        assertEquals("after remove 3_1", Integer.valueOf(8), tree1.root.getLeft().getRight().getKey());
        assertNull("after remove 3_2", tree1.root.getLeft().getRight().getRight());
        assertNull("after remove 3 find 7", tree1.search(7));
        assertEquals("after remove 3_4", Integer.valueOf(8), tree1.root.getLeft().successor().getKey());
        // Remove null
        assertNull("remove null", tree1.remove(null));
        // remove with two kids from right
        assertEquals("remove 4", Integer.valueOf(181), tree1.remove(18));
        assertEquals("after remove 4", Integer.valueOf(20), tree1.root.getRight().getRight().getKey());
        assertEquals("after remove 4_1", Integer.valueOf(17), tree1.root.getRight().getRight().getLeft().getKey());
        assertNull("after remove 4_2", tree1.root.getRight().getRight().getRight());
        assertNull("after remove 4 find 18", tree1.search(18));
        assertEquals("after remove 4_4", Integer.valueOf(17), tree1.root.getRight().successor().getKey());
        assertEquals("after remove 4_5", Integer.valueOf(20), tree1.root.getRight().getRight().getLeft().successor().getKey());
        assertNull("after remove 4_6", tree1.root.getRight().getRight().successor());
    }

    @Test
    public void testRemove2(){
        tree1.insert(10, 666);
        tree1.insert(5, 100);
        tree1.insert(15, 300);
        tree1.insert(3, 333);
        tree1.insert(7, 777);
        tree1.insert(12, 121);
        tree1.insert(19, 191);
        tree1.insert(2, 222);
        tree1.insert(8, 888);
        tree1.insert(17, 171);
        tree1.insert(20, 202);
        tree1.insert(18, 181);
        // remove with two node case 2
        assertEquals("remove 5", Integer.valueOf(300), tree1.remove(15));
        assertEquals("after remove 5", Integer.valueOf(17), tree1.root.getRight().getKey());
        assertEquals("after remove 5_1", Integer.valueOf(19), tree1.root.getRight().getRight().getKey());
        assertEquals("after remove 5_2", Integer.valueOf(18), tree1.root.getRight().getRight().getLeft().getKey());
        assertNull("after remove 5 find 15", tree1.search(15));
        assertEquals("after remove 5_4", Integer.valueOf(18), tree1.root.getRight().successor().getKey());
        assertEquals("after remove 5_5", Integer.valueOf(19), tree1.root.getRight().getRight().getLeft().successor().getKey());
        assertEquals("after remove 5_6", Integer.valueOf(19), tree1.root.getRight().getRight().getLeft().getParent().getKey());
        assertNull("after remove 5_7", tree1.root.getRight().getRight().getRight().successor());
    }

    @Test
    public void testRemove3(){
        // remove root
        tree1.insert(10, 666);
        tree1.insert(5, 100);
        tree1.insert(15, 300);
        tree1.insert(3, 333);
        tree1.insert(7, 777);
        tree1.remove(7);
        tree1.remove(3);
        tree1.remove(15);
        tree1.remove(5);
        assertEquals("remove 6", Integer.valueOf(666), tree1.remove(10));
        assertNull("remove 6 after", tree1.root);
        assertEquals("remove 6 after 2", 0, tree1.size());
    }

    @Test
    public void testInorder(){
        // inorder empty
        ArrayList<MyBST.MyBSTNode<Integer, Integer>> order1 = treeEmpty.inorder();
        assertEquals("inorder 1", 0, order1.size());
        // inorder regular
        MyBST.MyBSTNode<Integer, String> cse20 = new MyBST.MyBSTNode<>(20, "Jones", null);
        MyBST.MyBSTNode<Integer, String> cse12 = new MyBST.MyBSTNode<>(12, "Haytham", cse20);
        MyBST.MyBSTNode<Integer, String> cse11 = new MyBST.MyBSTNode<>(11, "Joe", cse12);
        MyBST.MyBSTNode<Integer, String> cse15 = new MyBST.MyBSTNode<>(15, "gary", cse12 );
        MyBST.MyBSTNode<Integer, String> cse8 = new MyBST.MyBSTNode<>(8, "Gerald", cse11);
        MyBST.MyBSTNode<Integer, String> cse95 = new MyBST.MyBSTNode<>(95, "Paul", cse20);
        MyBST.MyBSTNode<Integer, String> cse30 = new MyBST.MyBSTNode<>(30, "Brian", cse95);
        MyBST.MyBSTNode<Integer, String> cse21 = new MyBST.MyBSTNode<>(21, "Jones", cse30);
        MyBST.MyBSTNode<Integer, String> cse120 = new MyBST.MyBSTNode<>(120, "Zhou", cse95);
        MyBST.MyBSTNode<Integer, String> cse105 = new MyBST.MyBSTNode<>(105, "Mia", cse120);
        MyBST.MyBSTNode<Integer, String> cse123 = new MyBST.MyBSTNode<>(123, "Alex", cse120);
        MyBST.MyBSTNode<Integer, String> cse100 = new MyBST.MyBSTNode<>(100, "Sander", cse105);
        MyBST.MyBSTNode<Integer, String> cse96 = new MyBST.MyBSTNode<>(96, "DNE", cse100);
        MyBST.MyBSTNode<Integer, String> cse101 = new MyBST.MyBSTNode<>(101, "Daniel Kane", cse100);
        cse20.setLeft(cse12);   cse20.setRight(cse95);
        cse12.setLeft(cse11);   cse12.setRight(cse15);
        cse95.setLeft(cse30);   cse95.setRight(cse120);
        cse11.setLeft(cse8);
        cse30.setLeft(cse21);
        cse120.setLeft(cse105); cse120.setRight(cse123);
        cse105.setLeft(cse100);
        cse100.setLeft(cse96);  cse100.setRight(cse101);
        tree3.insert(20, "Jones");
        tree3.insert(12, "Haytham");
        tree3.insert(11, "Joe");
        tree3.insert(15, "gary");
        tree3.insert(8, "Gerald");
        tree3.insert(95, "Paul");
        tree3.insert(30, "Brian");
        tree3.insert(21, "Jones");
        tree3.insert(120, "Zhou");
        tree3.insert(105, "Mia");
        tree3.insert(123, "Alex");
        tree3.insert(100, "Sander");
        tree3.insert(96, "DNE");
        tree3.insert(101, "Daniel Kane");
        ArrayList<MyBST.MyBSTNode<Integer, String>> order2 = new ArrayList<>();
        order2.add(cse8);  order2.add(cse11);  order2.add(cse12);
        order2.add(cse15);  order2.add(cse20);  order2.add(cse21);
        order2.add(cse30);  order2.add(cse95);  order2.add(cse96);
        order2.add(cse100);  order2.add(cse101);  order2.add(cse105);
        order2.add(cse120);  order2.add(cse123);
        ArrayList<MyBST.MyBSTNode<Integer, String>> inorder2 = tree3.inorder();
        assertEquals("inorder 2 8", order2.get(0).getKey(), inorder2.get(0).getKey());
        assertEquals("inorder 2 11", order2.get(1).getKey(), inorder2.get(1).getKey());
        assertEquals("inorder 2 12", order2.get(2).getKey(), inorder2.get(2).getKey());
        assertEquals("inorder 2 15", order2.get(3).getKey(), inorder2.get(3).getKey());
        assertEquals("inorder 2 20", order2.get(4).getKey(), inorder2.get(4).getKey());
        assertEquals("inorder 2 21", order2.get(5).getKey(), inorder2.get(5).getKey());
        assertEquals("inorder 2 30", order2.get(6).getKey(), inorder2.get(6).getKey());
        assertEquals("inorder 2 95", order2.get(7).getKey(), inorder2.get(7).getKey());
        assertEquals("inorder 2 96", order2.get(8).getKey(), inorder2.get(8).getKey());
        assertEquals("inorder 2 100", order2.get(9).getKey(), inorder2.get(9).getKey());
        assertEquals("inorder 2 101", order2.get(10).getKey(), inorder2.get(10).getKey());
        assertEquals("inorder 2 105", order2.get(11).getKey(), inorder2.get(11).getKey());
        assertEquals("inorder 2 120", order2.get(12).getKey(), inorder2.get(12).getKey());
        assertEquals("inorder 2 123", order2.get(13).getKey(), inorder2.get(13).getKey());
        assertEquals("inorder 2 size", 14, tree3.inorder().size());
        assertEquals("inorder 2 first", Integer.valueOf(8), tree3.inorder().get(0).getKey());
    }

    @Test
    public void testIterator1() {
        MyBST<Integer, String> dsc = new MyBST<>();
        dsc.insert(40, "janine");
        dsc.insert(90, "suraj");
        dsc.insert(10, "suraj");
        dsc.insert(155, "ioana");
        dsc.insert(100, "babak");
        dsc.insert(80, "justin");
        dsc.insert(106, "soohyun");
        dsc.insert(95, "marina");
        dsc.insert(96, "giorgio");
        dsc.insert(180, "aaron");
        dsc.insert(20, "marina");
        dsc.insert(170, "llya");
        dsc.insert(102, "arun");
        dsc.insert(190, "jingbo");
        dsc.insert(140, "mikhail");
        dsc.insert(30, "marina");

        assertEquals(16, dsc.size());
        assertEquals("arun",  dsc.search(102));
        ArrayList<Integer> expect = new ArrayList<>();
        expect.add(10);
        expect.add(20);
        expect.add(30);
        expect.add(40);
        expect.add(80);
        expect.add(90);
        expect.add(95);
        expect.add(96);
        expect.add(100);
        expect.add(102);
        expect.add(106);
        expect.add(140);
        expect.add(155);
        expect.add(170);
        expect.add(180);
        expect.add(190);

        ArrayList<MyBST.MyBSTNode<Integer, String>> output = dsc.inorder();
        int correct = 0;
        for (int i = 0; i < dsc.size(); i++) {
            if (output.get(i).getKey().compareTo(expect.get(i)) == 0) {
                correct += 1;
            }
        }
        assertEquals(16, correct);

        dsc.remove(155);
        assertEquals(15, dsc.size());
        assertEquals(new Integer(170), dsc.root.getRight().getRight().getKey());
        assertEquals(new Integer(140), dsc.root.getRight().getRight().getLeft().getRight().getRight().getKey());
        assertEquals(new Integer(106), dsc.root.getRight().getRight().getLeft().getRight().getRight().getParent().getKey());
        assertEquals("marina", dsc.search(30));
        dsc.remove(10);
        assertEquals("marina", dsc.search(30));
        assertEquals(14, dsc.size());
        assertEquals(new Integer(20), dsc.root.getLeft().getKey());
        dsc.remove(20);
        assertEquals(13, dsc.size());
        assertEquals("marina", dsc.search(30));
        dsc.remove(30);
        assertEquals(12, dsc.size());
        dsc.remove(90);
        assertEquals(11, dsc.size());
        assertEquals(new Integer(95), dsc.root.getRight().getKey());
        dsc.insert(90, "suraj");
        assertEquals(new Integer(90), dsc.root.getRight().getLeft().getRight().getKey());
        assertEquals(new Integer(80), dsc.root.getRight().getLeft().getRight().getParent().getKey());
        assertEquals(new Integer(40), dsc.root.getRight().getLeft().getRight().getParent().getParent().getParent().getKey());
        dsc.remove(90);
        assertEquals(11, dsc.size());
        dsc.remove(40);
        assertEquals(new Integer(170), dsc.root.getRight().getKey());
        assertEquals(new Integer(95), dsc.root.getKey());
        dsc.remove(95);
        assertEquals(new Integer(106), dsc.root.getRight().getLeft().getRight().getKey());
        assertEquals(new Integer(140), dsc.root.getRight().getLeft().getRight().getRight().getKey());
        assertEquals(new Integer(102), dsc.root.getRight().getLeft().getRight().getLeft().getKey());
        dsc.remove(106);
        assertEquals(new Integer(140), dsc.root.getRight().getLeft().getRight().getKey());
        assertEquals(new Integer(102), dsc.root.getRight().getLeft().getRight().getLeft().getKey());
        assertEquals(new Integer(100), dsc.root.getRight().getLeft().getKey());
        dsc.remove(100);
        assertEquals(new Integer(96), dsc.root.getKey());
        assertEquals(new Integer(102), dsc.root.getRight().getLeft().getLeft().getKey());
        dsc.remove(170);
        assertEquals(new Integer(180), dsc.root.getRight().getKey());
        assertEquals(6, dsc.size());
        dsc.remove(180);
        assertEquals(new Integer(140), dsc.root.getRight().getLeft().getKey());
        dsc.remove(140);
        assertEquals(new Integer(102), dsc.root.getRight().getLeft().getKey());
        dsc.remove(96);
        assertEquals(new Integer(102), dsc.root.getKey());
        dsc.remove(102);
        assertEquals(new Integer(80), dsc.root.getLeft().getKey());
        dsc.remove(190);
        assertEquals(new Integer(80), dsc.root.getKey());
        dsc.remove(80);
        assertEquals(0, dsc.size());
    }

    @Test
    public void testIterator2() {
        MyBSTEC<Integer, String> iterator1 = new MyBSTEC<>();
        iterator1.insert(40, "janine");
        iterator1.insert(90, "suraj");
        iterator1.insert(10, "suraj");
        iterator1.insert(155, "ioana");
        iterator1.insert(100, "babak");
        iterator1.insert(80, "justin");
        iterator1.insert(106, "soohyun");
        iterator1.insert(95, "marina");
        iterator1.insert(96, "giorgio");
        iterator1.insert(180, "aaron");
        iterator1.insert(20, "marina");
        iterator1.insert(170, "llya");
        iterator1.insert(102, "arun");
        iterator1.insert(190, "jingbo");
        iterator1.insert(140, "mikhail");
        iterator1.insert(30, "marina");
        MyBSTEC<Integer, String>.MyBSTKeyIterator keyIterator1 = iterator1.getKeyIterator();
        MyBSTEC<Integer, String>.MyBSTValueIterator valueIterator1 = iterator1.getValueIterator();
        assertEquals(new Integer(10), keyIterator1.next());
        assertEquals(new Integer(20), keyIterator1.next());
        assertEquals(new Integer(30), keyIterator1.next());
        assertEquals(new Integer(40), keyIterator1.next());
        assertEquals(new Integer(80), keyIterator1.next());
        assertEquals(new Integer(90), keyIterator1.next());
        assertEquals(new Integer(95), keyIterator1.next());
        assertEquals(new Integer(96), keyIterator1.next());
        assertEquals(new Integer(100), keyIterator1.next());
        assertEquals(new Integer(102), keyIterator1.next());
        assertEquals(new Integer(106), keyIterator1.next());
        assertEquals(new Integer(140), keyIterator1.next());
        assertEquals(new Integer(155), keyIterator1.next());
        assertEquals(new Integer(170), keyIterator1.next());
        assertEquals(new Integer(180), keyIterator1.next());
        assertEquals(new Integer(190), keyIterator1.next());

        assertEquals("suraj", valueIterator1.next());
        assertEquals("marina", valueIterator1.next());
        assertEquals("marina", valueIterator1.next());
        assertEquals("janine", valueIterator1.next());
        assertEquals("justin", valueIterator1.next());
        assertEquals("suraj", valueIterator1.next());
        assertEquals("marina", valueIterator1.next());
        assertEquals("giorgio", valueIterator1.next());
        assertEquals("babak", valueIterator1.next());
        assertEquals("arun", valueIterator1.next());
        assertEquals("soohyun", valueIterator1.next());
        assertEquals("mikhail", valueIterator1.next());
        assertEquals("ioana", valueIterator1.next());
        assertEquals("llya", valueIterator1.next());
        assertEquals("aaron", valueIterator1.next());
        assertEquals("jingbo", valueIterator1.next());
        assertNull(valueIterator1.next);
        assertFalse(valueIterator1.hasNext());
    }

    @Test
    public void testIterator3() {
        MyBSTEC<Integer, String> iterator1 = new MyBSTEC<>();
        iterator1.insert(40, "janine");
        iterator1.insert(90, "suraj");
        iterator1.insert(10, "suraj");
        iterator1.insert(155, "ioana");
        iterator1.insert(100, "babak");
        iterator1.insert(80, "justin");
        iterator1.insert(106, "soohyun");
        iterator1.insert(95, "marina");
        iterator1.insert(96, "giorgio");
        iterator1.insert(180, "aaron");
        iterator1.insert(20, "marina");
        iterator1.insert(170, "llya");
        iterator1.insert(102, "arun");
        iterator1.insert(190, "jingbo");
        iterator1.insert(140, "mikhail");
        iterator1.insert(30, "marina");
        MyBSTEC<Integer, String>.MyBSTKeyIterator keyIterator1 = iterator1.getKeyIterator();
        keyIterator1.next();
        keyIterator1.next();
        assertEquals(16, iterator1.size());
        assertEquals(new Integer(20), keyIterator1.lastVisited.getKey());
        keyIterator1.remove();
        assertNull(keyIterator1.lastVisited);
        keyIterator1.next();
        assertEquals(15, iterator1.size());
        assertEquals(new Integer(40), keyIterator1.next.getKey());
        keyIterator1.next();
        assertEquals(new Integer(40), keyIterator1.lastVisited.getKey());
        keyIterator1.remove();
        assertEquals(new Integer(80), keyIterator1.next.getKey());
        assertNull(keyIterator1.lastVisited);
        assertEquals(14, iterator1.size());
        assertEquals(new Integer(80), iterator1.root.getKey());
        keyIterator1.next();
        keyIterator1.next();
        keyIterator1.next();
        keyIterator1.next();
        assertEquals(new Integer(96), keyIterator1.lastVisited.getKey());
        keyIterator1.remove();
        assertNull(keyIterator1.lastVisited);
        assertEquals(new Integer(100), keyIterator1.next.getKey());
        keyIterator1.next();
        keyIterator1.next();
        keyIterator1.next();
        keyIterator1.next();
        keyIterator1.next();
        keyIterator1.remove();
        assertNull(keyIterator1.lastVisited);
        assertEquals(new Integer(170), keyIterator1.next.getKey());
        keyIterator1.next();
        assertEquals(new Integer(170), keyIterator1.lastVisited.getKey());
        keyIterator1.next();
        keyIterator1.remove();
        assertNull(keyIterator1.lastVisited);
        assertEquals(new Integer(190), keyIterator1.next.getKey());
        assertEquals(11, iterator1.size());
        assertEquals(new Integer(106), iterator1.root.getRight().getRight().getLeft().getRight().getKey());
        assertEquals(new Integer(30), iterator1.root.getLeft().getRight().getKey());
    }

    @Test
    public void testIterator4() {
        MyBSTEC<Integer, String> iterator1 = new MyBSTEC<>();
        iterator1.insert(40, "janine");
        iterator1.insert(90, "suraj");
        iterator1.insert(10, "suraj");
        iterator1.insert(155, "ioana");
        iterator1.insert(100, "babak");
        iterator1.insert(80, "justin");
        iterator1.insert(106, "soohyun");
        iterator1.insert(95, "marina");
        iterator1.insert(96, "giorgio");
        iterator1.insert(180, "aaron");
        iterator1.insert(20, "marina");
        iterator1.insert(170, "llya");
        iterator1.insert(102, "arun");
        iterator1.insert(190, "jingbo");
        iterator1.insert(140, "mikhail");
        iterator1.insert(30, "marina");
        MyBSTEC<Integer, String>.MyBSTKeyIterator keyIterator1 = iterator1.getKeyIterator();
        keyIterator1.next();
        keyIterator1.remove();
        assertNull(keyIterator1.lastVisited);
        assertEquals(new Integer(20), keyIterator1.next.getKey());
        keyIterator1.next();
        assertEquals(new Integer(20), keyIterator1.lastVisited.getKey());
        assertEquals(new Integer(30), keyIterator1.next.getKey());
        keyIterator1.next();
        keyIterator1.next();
        assertEquals(new Integer(40), keyIterator1.lastVisited.getKey());
        keyIterator1.remove();
        assertEquals(new Integer(80), keyIterator1.next.getKey());
        assertNull(keyIterator1.lastVisited);
        keyIterator1.next();
        assertEquals(new Integer(80), keyIterator1.lastVisited.getKey());
        keyIterator1.next();
        keyIterator1.remove();
        assertNull(keyIterator1.lastVisited);
        assertEquals(new Integer(95), keyIterator1.next.getKey());
        keyIterator1.next();
        keyIterator1.next();
        keyIterator1.next();
        assertEquals(new Integer(100), keyIterator1.lastVisited.getKey());
        keyIterator1.remove();
        assertEquals(new Integer(102), keyIterator1.next.getKey());
        keyIterator1.next();
        assertEquals(new Integer(102), keyIterator1.lastVisited.getKey());
        assertEquals(new Integer(106), keyIterator1.next.getKey());
        keyIterator1.next();
        keyIterator1.next();
        keyIterator1.next();
        assertEquals(new Integer(155), keyIterator1.lastVisited.getKey());
        keyIterator1.remove();
        assertEquals(new Integer(170), keyIterator1.next.getKey());
        assertNull(keyIterator1.lastVisited);
        assertEquals(new Integer(106), iterator1.root.getRight().getLeft().getRight().getKey());
        assertEquals(new Integer(95), iterator1.root.getRight().getLeft().getLeft().getRight().getParent().getKey());
    }

    @Test
    public void averiSuccessor() {
        MyBST<Integer, String> dsc = new MyBST<>();
        dsc.insert(40, "janine");
        dsc.insert(90, "suraj");
        dsc.insert(10, "suraj");
        dsc.insert(155, "ioana");
        dsc.insert(100, "babak");
        dsc.insert(80, "justin");
        dsc.insert(106, "soohyun");
        dsc.insert(95, "marina");
        dsc.insert(96, "giorgio");
        dsc.insert(180, "aaron");
        dsc.insert(20, "marina");
        dsc.insert(170, "llya");
        dsc.insert(102, "arun");
        dsc.insert(190, "jingbo");
        dsc.insert(140, "mikhail");
        dsc.insert(30, "marina");

        ArrayList<Integer> expect = new ArrayList<>();
        expect.add(20);
        expect.add(30);
        expect.add(40);
        expect.add(80);
        expect.add(90);
        expect.add(95);
        expect.add(96);
        expect.add(100);
        expect.add(102);
        expect.add(106);
        expect.add(140);
        expect.add(155);
        expect.add(170);
        expect.add(180);
        expect.add(190);

        ArrayList<MyBST.MyBSTNode<Integer, String>> output = dsc.inorder();
        int correct = 0;
        for (int i = 0; i < dsc.size() - 1; i++) {
            if (output.get(i).successor().getKey().compareTo(expect.get(i)) == 0) {
                correct += 1;
            }
        }
        assertEquals(15, correct);
        assertNull(output.get(15).successor());
    }
}
