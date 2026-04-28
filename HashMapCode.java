import java.security.Key;
import java.util.*;

public class HashMapCode {
    static class HashMap<K,V>{ //defining key and value which type is not know now
        //Linked list node where each node has key and value
        private class Node{
            K key;
            V value;

            public Node(K key,V value){
                this.key= key;
                this.value=value;
            }
        }

        private int n; //no of nodes
        private int N; //no of buckets
        private  LinkedList<Node>[] buckets; //buckets is array name and bucket array has type Linkedlist ko node

        @SuppressWarnings("unchecked")
        //constructor of hashMap
        public HashMap(){
            this.N= 4;
            this.buckets =new LinkedList[4];
            //creating new linkedlist in each bucket
            for(int i=0;i<4;i++){
                this.buckets[i] = new LinkedList<>(); //harek bucket ma naya linkedlist
            }
        }
        public int hashFunction(K key){ //bucket index value should be between 0 to N-1
            int bucketIndex = key.hashCode();
            return Math.abs(bucketIndex) % N;
        }

        public int searchInLinkedList(K key,int bucketIndex){
            LinkedList<Node> ll =buckets[bucketIndex];
            int dataIndex=0;
            for(int i=0;i<ll.size();++i){
                if(ll.get(i).key==key){ //ll.get(i) gives node and if node.key==key
                    return i; //i is dataIndex
                }
            }
            return -1; //if key doesnt exists

        }
        private void rehash(){
            LinkedList<Node> oldBucket[] =buckets;//storing old buckets values in new Ll
            buckets = new LinkedList[N*2]; //increase the no of bucket by 2 times

            //creating new empty linkedlist for each bucket
            for(int i=0;i<N*2;++i){
                buckets[i] =new LinkedList<>();
            }

            for(int i=0; i<oldBucket.length; ++i){
                LinkedList<Node> ll =oldBucket[i];
                for(int j=0;j<ll.size();++j){
                    Node node =ll.get(j);
                    put(node.key,node.value);
                }
            }
        }

        public void put(K key,V value){
            int bucketIndex=hashFunction(key);
            int dataIndex=searchInLinkedList(key,bucketIndex);

            if(dataIndex == -1){ //key does not exist
                //naya node banara key value add garney if there's no key
                buckets[bucketIndex].add(new Node(key,value));
                n++;
            }else{ //key exists
                Node data= buckets[bucketIndex].get(dataIndex);
                data.value=value;

            }
            //checking if lambda>2
            double lambda=(double)n/N;
            if(lambda > 2.0){
                //rehashing
            }
        }
    }
    public static void main(String []args){
        HashMap<String,Integer> map =new HashMap<>();
        map.put("Nepal",90);
        map.put("Us",150);
        map.put("China",100);
        map.put("Africa",90);
        System.out.println(map);


    }
}
