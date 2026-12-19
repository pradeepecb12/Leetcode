#include <string.h>
bool isPrefixString(char* s, char** words, int wordsSize) {
    int k=0;
    int len=strlen(s);
    for(int i=0;i<wordsSize;i++){
        for(int j=0;words[i][j]!='\0';j++){
            if(k >=len  || words[i][j]!=s[k]){
                return false;
            }

            

            
            k++;
        }
        if(k==len){
            return true;
        }
    }
    return false;


    
    
}