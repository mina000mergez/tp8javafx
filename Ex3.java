package application;

import java.io.*;
import java.util.StringTokenizer;

public class Ex3 {

	public static void main(String[] args) throws IOException{
		
		BufferedReader fichier = new BufferedReader(new FileReader("c:\\fichiers\\in.txt"));
		
		String ligne;
		
		int nbLignes = 0;
		int nbMots= 0;
		int nbChars= 0;
				
				
		while((ligne = fichier.readLine()) != null) {
			nbLignes++;
			
			nbChars += ligne.length();
			
			StringTokenizer st = new StringTokenizer(ligne);
			nbMots += st.countTokens();
			
			
			
		}
		
		fichier.close();
		
		System.out.println("Number of Lines: "+ nbLignes);
		System.out.println("Number of words : " + nbMots);
        System.out.println("Number of chars : " + nbChars);
		

	}

}

