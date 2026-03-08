import java.util.Scanner;

class Word{
    String word;
    
    Word(String word){
        this.word=word;
        
    }

    String modifyWord(String w){
        if(isRepatedString(w)){
            return "Already this word assigned";
        }
        word=w;
        return "Word Changed";
    }

    boolean isRepatedString(String w){
        return word.equals(w);
    }

    int getVowelsCount(){
        return countVowels();
    }

    int getWordsCount(){
        return countWords();
    }

    String getLongestWord(){
        return findLongestWord();
    }

    void displayInfo(){
        System.out.println("Entered Word : "+word+"\nWords : "+getWordsCount()+"\nVowels : "+getVowelsCount()+"\nLongest Word : "+getLongestWord());
    }

    int countWords(){
        int words=0;
        String[] wordsList=word.split(" ");
        words=wordsList.length;
        return words;
   }

    int countVowels(){
            String[] chars=word.split("");
            int vowelCount=0;
            char[] vowels={'a','e','i','o','u'};
            for(String s:chars)
            {
                for(char c:vowels){
                    if(s.toLowerCase().equals(""+c)){
                        vowelCount+=1;
                    }
                }
                
            }

            return vowelCount;
    }

    String findLongestWord(){
        String[] wordsList=word.split(" ");
        String longestWord=wordsList[0];
        for(int i=1;i<wordsList.length;i++){
            if(wordsList[i].length()>longestWord.length()){
                longestWord=wordsList[i];
            }
        }
        return longestWord;
   }

   String toCamelCase(){
         String[] words =word.split(" ");
        String   result="";
        for(String s:words){
            result+=Character.toUpperCase(s.charAt(0))+s.substring(1,s.length())+" ";
        }
        result=Character.toLowerCase(result.charAt(0))+result.substring(1,result.length());

        return result;
   }

   String toPascalCase(){
        String[] words =word.split(" ");
        String   result="";
        for(String s:words){
            result+=Character.toUpperCase(s.charAt(0))+s.substring(1,s.length())+" ";
        }
        return result;
   }

   String toSnakeCase(){
    String[] words=word.split(" ");
    String result="";
    for(String s:words){
        result+=s.toLowerCase()+"_";
    }
    result=result.substring(0,result.length()-1);
    return result;
   }

   String toKebabCase(){
    String[] words=word.split(" ");
    String result="";
    for(String s:words){
        result+=s.toLowerCase()+"-";
    }
    result=result.substring(0,result.length()-1);
    return result;

   }

   String convertToUpperCase(){
    return word.toUpperCase();
   }

   String convertToLowerCase(){
    return word.toLowerCase();
   }
}



class WordAnalyzer{
    public static void main(String[] args) {
        
    //     Word w=new Word("Java Makes Programming Interesing");

    //     w.displayInfo();
    

    //    System.out.println( w.modifyWord("Java Makes Programming Interesing"));

    Scanner in=new Scanner(System.in);
    System.out.println("Enter any sentence : ");
    String word=in.nextLine();

    Word w=new Word(word);

    byte choice=0;

    do{
        System.out.println("\n1=> Modify Word\n2=>Get Vowel Count\n3=>Get Words Count\n4=> Get Longest Word\n5=> Convert to CamelCase\n6=> Convert to PascalCase\n7=> Convert to KebabCase\n8=> Convert to SnakeCase\n9=> Convert to LowerCase\n10=> Convert to UpperCase\n11=> Display Word Details\n12=> Exit");
        System.out.println("Enter your choice : ");
        choice=in.nextByte();
        System.out.println();
        if(choice>1&&choice<12){
            System.out.println("Entered Word : "+word);
        }
        switch (choice) {
            case 1:
                in.nextLine();
                System.out.println("Enter you word : ");
                word=in.nextLine();
                System.out.println(w.modifyWord(word));
                break;
            case 2:
                System.out.println("Total vowel count : "+w.getVowelsCount());
                break;
            case 3:
                System.out.println("Total Words Count : "+w.getWordsCount());
                break;
            case 4:
                System.out.println("Longest Word is "+w.getLongestWord());
                break;
            case 5:
                System.out.println("Camel case : "+w.toCamelCase());
                break;
            case 6:
                System.out.println("Pascal Case : "+w.toPascalCase());
                break;
            case 7:
                System.out.println("Khebab Case : "+w.toKebabCase());
                break;
            case 8:
                System.out.println("Snake Case : "+w.toSnakeCase());
                break;
            case 9:
                System.out.println("Lower Case : "+w.convertToLowerCase());
                break;
            case 10:
                System.out.println("Upper Case : "+w.convertToUpperCase());
                break;
            case 11:
                w.displayInfo();
                break;
            case 12:
                System.out.println("Thanks for visiting");
                break;
            default:
                System.out.println("Enter valid input");
                break;
        }
    }while(choice!=12);
    
    }
}
