package lecture.chapter03.tests;

import lecture.chapter01.TelephoneBookEntry;
import lecture.chapter03.IFIterator;
import lecture.chapter03.IKey;
import lecture.chapter03.SList;
// ggf. anpassen:
// import ue_2.matrnr.TelephoneBookEntry;
// import ue_2.matrnr.TelephoneBookEntryKey;

public class TestSList {
    public static <TelephoneBookEntryKey> void main(String[] args) {
        SList studentList = new SList();

        Student student = new Student("Volker", "Christian", "MTD0100001");
        studentList.prepend(student);

        student = new Student("Albert", "Einstein", "MTD0100002");
        studentList.prepend(student);

        student = new Student("Wolfgang", "Ambros", "MTD0100003");
        studentList.prepend(student);

        StudentKeys.SurNameKey nameKey = new StudentKeys.SurNameKey("Einstein");
        student = (Student) studentList.search(nameKey);
        if (student != null) {
            System.out.println(student);
        }

        StudentKeys.MatrNrKey matrNrKey = new StudentKeys.MatrNrKey("MTD0100002");
        student = (Student) studentList.search(matrNrKey);
        if (student != null) {
            System.out.println(student);
            studentList.remove(student);
        }

        matrNrKey = new StudentKeys.MatrNrKey("MTD0100003");
        student = (Student) studentList.search(matrNrKey);
        if (student != null) {
            System.out.println(student);

        }
        SList list = new SList();
        Student s1 = new Student("Anna", "Long", "MTD0100004");
        Student s2 = new Student("Ben", "Tao", "MTD0100005");
        Student s3 = new Student("Carla", "Wichtig", "MTD0100006");

        list.append(s1);
        list.append(s2);
        list.append(s3);

        // Ausgabe mit Iterator prüfen
        IFIterator it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        SList list1 = new SList();

        Student s4 = new Student("Warna", "kanta", "MTD0100007");
        Student s5 = new Student("Tom", "Smith", "MTD0100008");
        Student s6 = new Student("Clara", "Robert", "MTD0100009");

        list1.prepend(s4);
        list1.insert(s4, s5);     // Ben hinter Anna
        list1.insert(s5, s6);     // Clara hinter Ben

        IFIterator it1 = list1.iterator();
        while (it1.hasNext()) {
            System.out.println(it1.next());

        }

        System.out.println();
        System.out.println();
        SList list2 = new SList();

        Student s7 = new Student("Fox", "Norin", "MTD0100009");
        Student s8 = new Student("Tom", "Smith", "MTD0100008");
        Student s9 = new Student("Ling", "Norin", "MTD0100009");

        list2.prepend(s7);
        list2.prepend(s8);
        list2.prepend(s9);

        IKey key = new StudentKeys.SurNameKey("Norin");

        SList result = list2.searchAll(key);

        IFIterator Norin = result.iterator();
        while (Norin.hasNext()) {
            System.out.println(Norin.next());
        }


        SList phoneList = new SList();

        TelephoneBookEntry t1 = new TelephoneBookEntry(
                "Lena",
                "Huber",
                "Wien",
                "Hauptstraße 1",
                new String[]{"0676 1111111", "01 2345678"}
        );

        TelephoneBookEntry t2 = new TelephoneBookEntry(
                "Jonas",
                "Huber",
                "Graz",
                "Parkgasse 3",
                new String[]{"0664 2222222"}
        );

        TelephoneBookEntry t3 = new TelephoneBookEntry(
                "Lena",
                "Huber",
                "Linz",
                "Bahnhofstraße 5",
                new String[]{"0680 3333333"}
        );

        phoneList.prepend(t1);
        phoneList.prepend(t2);
        phoneList.prepend(t3);

        // Anonymer Key für (Name, Nachname) - nur Testcode, keine extra Klasse
        IKey phoneKey = new IKey() {
            @Override
            public boolean matches(Object data) {
                if (!(data instanceof TelephoneBookEntry)) {
                    return false;
                }
                TelephoneBookEntry entry = (TelephoneBookEntry) data;
                return "Lena".equals(entry.getName()) &&
                        "Huber".equals(entry.getSurName());
            }
        };

        // search(): erster Treffer
        TelephoneBookEntry first = (TelephoneBookEntry) phoneList.search(phoneKey);
        if (first != null) {
            System.out.println("Erster Treffer (search):");
            System.out.println(first.getName() + " " + first.getSurName() + ", "
                    + first.getCity() + ", " + first.getStreet());
        }

        // searchAll(): alle Treffer
        System.out.println();
        System.out.println("Alle Treffer (searchAll):");

        SList phoneResults = phoneList.searchAll(phoneKey);
        IFIterator phoneIt = phoneResults.iterator();
        while (phoneIt.hasNext()) {
            TelephoneBookEntry entry = (TelephoneBookEntry) phoneIt.next();
            System.out.println(entry.getName() + " " + entry.getSurName() + ", "
                    + entry.getCity() + ", " + entry.getStreet());
        }
    }
}
