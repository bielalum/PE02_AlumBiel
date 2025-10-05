package Entregues.PE02;

import java.util.Scanner;

public class PE02 {
    public static void main(String[] args) {

        //Creació de l'escàner
        Scanner entrada = new Scanner(System.in);

        //Definir variables
        String n,penal; 
        n=System.lineSeparator(); //He afegit aquesta línia que he trobat per internet perque permet afegir interlineats sense haver de crear un syso buit entre línia i línia. Així el text es llegeix millor.
                                  //Tot i així, he hagut d'afegir syso buits s les línies de després d'escriure per teclat
        boolean suor,decisio1,decisio2,decisio3,decisio4; //Variables booleanes que he utilitzat
    
        //Text d'introducció a la història i decisió que es tindrà en compte més endavant
        System.out.println();
        System.out.println("Ets un jugador de futbol i estàs jugant un partit important."+n);
        System.out.println("El marcador va 2-2 i és l'última jugada. Estàs esgotat i xop de suor."+n);
        System.out.println("Què fas? True = Netejar-te la suor / False = No netejar-te la suor."+n);
        suor = entrada.nextBoolean();
        System.out.println();
        System.out.println("T'arriba la pilota dins l'àrea rival. Ve un defensa a aturar-te, i al mateix temps un company teu està sol a la banda dreta."+n);





        //Primera decisió
        System.out.println("Continues amb la pilota (True) o la passes al company (False)?"+n);
        decisio1 = entrada.nextBoolean();
        //Si decidim continuar amb la pilota:
        if (decisio1) {
        System.out.println();
        System.out.println("Has escollit continuar amb la pilota. El defensa està cada cop més a prop, has de decidir ràpid:"+n); 
        System.out.println("Intentar regatejar al defensa (True) o quedar-te quiet (False)."+n); 
        decisio2 = entrada.nextBoolean();


                    //Segona decisió, aquí hem decidit regatejar al defensa
                    if (decisio2) {
                    System.out.println();    
                    System.out.println("Perfecte, has escollit regatejar al defensa, però, per l'esquerra (True) o per la dreta (False)?"+n);
                    decisio3 = entrada.nextBoolean();

                                if (decisio3 && suor==true) { //Si regategem per l'esquerra i ens hem netejat la suor:
                                System.out.println();
                                System.out.println("T'en vas per l'esquerra i li fas un regat espectacular, et quedes sol davant el porter, xutes i..."+n);
                                System.out.println("GOOOOOOL! Aconsegueixes la victòria, 3-2, i ets l'heroi de l'equip."+n);
                                System.out.println("FINAL FELIÇ"+n);
                                
                                }

                                else if (decisio3 && suor==false) { //Si regategem per l'esquerra i NO ens hem netejat la suor
                                System.out.println();
                                System.out.println("T'en vas per l'esquerra i li fas un regat espectacular, et quedes sol davant el porter, et prepares per xutar i..."+n);
                                System.out.println("Et cau una gota de suor als ulls! No veus bé al moment de xutar i el tir surt desviat."+n);
                                System.out.println("FINAL TRIST"+n);
                                }

                                else { // Si regategem per la dreta
                                System.out.println();
                                System.out.println("T'en vas per la dreta, el defensa endevina la teva intenció i et treu la pilota."+n);
                                System.out.println("L'àrbitre xiula el final del partit i empateu 2-2."+n);
                                System.out.println("FINAL TRIST"+n);
                                }

                                }
                    //Aquesta és l'altre opció de la segona decisió, quedar-se quiet            
                    else {


                    System.out.println("Et quedes quiet per confondre al defensa, el qual et fa una dura entrada, provocant penal."+n);
                    System.out.println("On el xutes? esquerra / mig / dreta"+n);
                    penal = entrada.next(); //He creat aquesta variable String per poder-la fer servir en el switch


                        switch (penal) { //Com que són més de dues opcions he inclós un switch, amb un case per cada una de les tres direccions i els seus syso corresponents
                            case "esquerra":
                            System.out.println();
                            System.out.println("Agafes embranzida, xutes i..."+n);
                            System.out.println("El porter endevina la direcció del tir i l'atura."+n);
                            System.out.println("L'àrbitre xiula el final del partit i empateu 2-2."+n);
                            System.out.println("FINAL TRIST"+n);
                            break;

                            case "mig":
                            System.out.println();
                            System.out.println("Agafes embranzida, xutes i..."+n);
                            System.out.println("GOOOOOOL! Marques amb un tir potent i centrat, aconsegueixes la victòria, 3-2, i ets l'heroi de l'equip."+n);
                            System.out.println("FINAL FELIÇ"+n);
                            break;

                            case "dreta":
                            System.out.println();
                            System.out.println("Agafes embranzida, xutes i..."+n);
                            System.out.println("La pilota dona al pal..."+n);
                            System.out.println("...però rebota cap a dins i marques. GOOOOOOL! Marques amb un tir èpic, aconsegueixes la victòria, 3-2, i ets l'heroi de l'equip."+n);
                            System.out.println("FINAL FELIÇ"+n);
                            break;


                            default:
                                break;
                        }
                        }
                    }

        //Aquesta és l'altre opció de la primera decisió, passar la pilota al company      
        else{

        System.out.println("Passes la pilota al teu company i comença a córrer per la banda."+n);
        System.out.println("Li demanes un centre (True) o li deixes finalitzar (False)?"+n);
        decisio4 = entrada.nextBoolean();

                    if (decisio4) { //Si demanem el centre hi ha dues opcions segons la decisió 0
                        

                        if (decisio4 && suor==true) { //Si demanem el centre i ens hem netejat la suor:
                        System.out.println();
                        System.out.println("El teu company et posa el centre, saltes, remates i..."+n);
                        System.out.println("GOOOOOOL! Marques gol de cap i aconsegueixes la victòria 3-2, amb una gran jugada col·lectiva."+n);
                        System.out.println("FINAL FELIÇ"+n);

                                                    }

                        else{ //Si demanem el centre i NO ens hem netejat la suor:
                        System.out.println();
                        System.out.println("El teu company et posa el centre, però et cau una gota de suor als ulls."+n);
                        System.out.println("Et distreus per un segon i quan arriba la pilota no hi ha ningú per rematar-la."+n);
                        System.out.println("L'àrbitre xiula el final del partit i empateu 2-2."+n);
                        System.out.println("FINAL TRIST"+n);

                        }                            



                                }

                    //Aquesta és l'altre opció, deixar al nostre company fer la jugada
                    else{
                    System.out.println();
                    System.out.println("Confies en el teu company i li deixes finalitzar la jugada."+n);
                    System.out.println("Entra decidit a l'àrea, xuta i..."+n);
                    System.out.println("FORA! La pilota va massa forta i dona al travesser. L'àrbitre xiula el final del partit i empateu 2-2."+n);
                    System.out.println("FINAL TRIST"+n);


                    }

            }

        entrada.close();
        
    }
  
    }