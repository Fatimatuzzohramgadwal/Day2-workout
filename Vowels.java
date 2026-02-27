class Vowels{
    public static int countVowels(String str) {
        int count = 0;
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println("Vowels in 'Hello': " + countVowels("Hello"));
        System.out.println("Vowels in 'Programming': " + countVowels("Programming"));
        System.out.println("Vowels in 'JAVA': " + countVowels("JAVA"));
    }
}