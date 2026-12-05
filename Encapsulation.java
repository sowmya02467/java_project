
class Encapsulation{



// //Encapsulation అంటే ఏమిటి?
// Encapsulation అంటే మన data ని protect చేయడం.

// మన class లో variables మరియు methods ని ఒకచోట ఉంచి, variables ని direct గా access చేయకుండా control చేయడం.


// 1. Real-time example – ATM Machine
// ఒక ATM machine తీసుకో.

// నీ bank account లో ₹50,000 balance ఉంది అనుకుందాం.

// నువ్వు ATM కి వెళ్లి balance check చేయగలవు. Money withdraw చేయగలవు.

// కానీ ATM లోపల ఉన్న balance variable ని direct గా మార్చలేవు కదా!

// అలాగే Java లో కూడా మన data ని private గా ఉంచి, getter మరియు setter methods ద్వారా access చేస్తాము.
// Encapsulation = Data Hiding + Controlled Access

// Keyword / Method	ఉపయోగం
// private	Data ని direct access నుంచి protect చేస్తుంది
// public	బయట నుంచి access చేయడానికి అనుమతిస్తుంది
// Getter	Value ని చదవడానికి
// Setter	Value ని update చేయడానికి
private int balance = 50000;
public int getBalance(){
    return balance;
}

public void setBalance(int amount){
    balance = amount;
}
    public static void main(String[] args){
 Encapsulation b1 = new Encapsulation();
System.out.println(b1.getBalance());
b1.setBalance(60000);
System.out.println(b1.getBalance());






    }
}