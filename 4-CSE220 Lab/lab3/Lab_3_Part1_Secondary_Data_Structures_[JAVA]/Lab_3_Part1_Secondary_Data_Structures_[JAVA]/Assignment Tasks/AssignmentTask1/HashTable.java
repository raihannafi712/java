/*You will have to complete the PairNode Contrustor first
 then within this class you only have to complete two methods
 hashFunction() and remove()
 the rest of the methods are already written
 DO NOT TOUCH any other methods or codes*/
public class HashTable {

    //ht is the HashTable array that stores the PairNode objects
    //It is an intance variable
    private PairNode[] ht;

    //Constructor that initializes the HashTable array
	//DO NOT change and DO NOT SUBMIT this method
    public HashTable(int size){
        this.ht = new PairNode[size];
    }

    //This method is called to insert each pair from the 2D Array
	//DO NOT change and DO NOT SUBMIT this method
    public void createFromArray(Object[][] arr){
        for( Object[] x: arr )
            this.insert( x );
    }

    //The insert() method inserts the pair into proper Hashed Index
	//This method is already written including collision resolve using Forward Chaining
	//DO NOT change and DO NOT SUBMIT this method
    public void insert(Object[] keyValuePair){
        Integer key = (Integer)keyValuePair[0];
        String value = (String)keyValuePair[1];

        int idx = hashFunction(key); 
        if ( idx==-1 ) {
            //leaving it blank
        } else if ( ht[idx]==null ){
            ht[idx] = new PairNode(value, key);
        } else {
            PairNode pair = new PairNode(value, key);
            pair.next = ht[idx];
            ht[idx] = pair;
        }
    }

    //This method basically prints the HashTable
	//DO NOT change and DO NOT SUBMIT this method
    public void printHashTable(){
        for(int i=0; i<ht.length; i++){
            System.out.print( i+": " );
            PairNode pNode = ht[i];
            if( pNode==null ) System.out.println("null");
            while (pNode!=null){
                System.out.print("("+pNode.key+", '"+pNode.value+"') --> ");
                if (pNode.next==null) System.out.println("null");
                pNode = pNode.next;
            }
        }
    }

	//you need to COMPLETE this method and MUST SUBMIT IT
    //Complete this method first the write remove
    private int hashFunction( Integer key ){
        
        int idx = (key + 3) % 6;

        return idx; 
    }


	//you need to COMPLETE this method and MUST SUBMIT IT
    //before writing remove you should complete hashFunction
    public void remove( Integer key ){


        int idx = hashFunction(key);

        PairNode current = ht[idx];
        PairNode prev = null;                           //We need prev as we will be removing nodes from the middle


        while (current != null ) {


            if (current.key.equals(key)) {              //current.key == key compares Integer objects, not values. If key is an Integer, == checks whether both variables point to the same object. Java caches Integer objects only for -128 to 127, so this works by accident for the sample keys (34, 4, 6, 3, 22). With a key like 1000, two equal Integers are different objects, so the match fails and nothing gets removed.Use .equals() instead:
                ////CASE1 (first node)
                if (prev == null) {                     //If key matches the first node. Just make the head the 2nd one
                    ht[idx] = current.next;
                // CASE 2 (last or middle node)
                } else {
                    prev.next = current.next;           /* Middle or end node matches so remove it */

                }
                return;

            } else {
                prev = current;
                current = current.next;

            }
        }
    
        
        // int idx = hashFunction(key);

        // PairNode current = ht[idx];
        // PairNode prev = null;                           //We need prev as we will be removing nodes from the middle

        // while (current != null ) {
            
        //     if (current.key.equals(key)) {              //current.key == key compares Integer objects, not values. If key is an Integer, == checks whether both variables point to the same object. Java caches Integer objects only for -128 to 127, so this works by accident for the sample keys (34, 4, 6, 3, 22). With a key like 1000, two equal Integers are different objects, so the match fails and nothing gets removed.Use .equals() instead:
                
        //         if (prev == null) {                     //If key matches the first node. Just make the head the 2nd one
        //             ht[idx] = current.next;             

        //         } else {
        //             prev.next = current.next;           /* Middle or end node matches so remove it */

        //         }
        //         return;

        //     } else {
        //         prev = current;
        //         current = current.next;

        //     }
        // }
    }

}
