package application;

import java.io.*;


public class Ex2 {
	
	public static String lireMot(String msg) throws IOException {
		
		BufferedReader keyboard;
		keyboard = new BufferedReader(new InputStreamReader(System.in));
		System.out.print(msg);
		return keyboard.readLine();
	}
	
	
	public static void main(String[] args) throws IOException {
		
		String login, password;
        boolean trouve = false;
        
        login = lireMot("Entrer login : ");
        password = lireMot("Entrer mot de passe : ");
        
        BufferedReader fichier = new BufferedReader(new FileReader("C:\\fichiers\\in.txt"));
        
        String ligne;
        
        while(( ligne = fichier.readLine()) != null) {
        	
        	String[] phrase = ligne.split("/");
        	
        	String logFichier = phrase[0];
            String passFichier = phrase[1];
            
            if (login.equals(logFichier) && password.equals(passFichier)) {
                trouve = true;
            }
            
        fichier.close();
        
        
        if(trouve) {
        	System.out.println("Authentification reussi");
        	
        }
        else {
        	System.out.println("Authentification reussi");
        }
            
            
        	
        }
        
	
	}

	}





