package week4;

class harshDad {
    int height() {
        return 510;
    }
}

class harsh extends harshDad {
    int height() {
        return 6;
    }

    public class InheritanceEx {
        public static void main(String[] args) {
            harsh obj = new harsh();

        }
    }
}