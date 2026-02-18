package Ordenamiento;
public class Apunte {
/*  Ordenamientos QUICKSHORT- creado por tony hoare en 1960 basabo en la division de la lista en diferentes
 particiones (dividirpara vencer), el metodo se basa en dividir ls elementos n en dos partes separadas por un solo elemento
 A)Particion Izq
 B)Particion Derecha
 C)Elemento Central o Pivote
 
 5218397
 pivote 5
 213        5       897 (ya quedo enmedio)
 pivote 2
 1      2       3       5       897
 pivote 8
 123        5       7       8       9
 
 piviote 6 
 i=o->  <-j=9
 la i se detiene en  0 y se intercambian los valores 
 */


 void QUICKSHORT (int []a,int primero,int ultimo){
    int i,j,central,pivote,aux;
    central=(primero-ultimo)/2;
    pivote=a[central];
    j=ultimo; i=primero;
    do { 
        while (a[i]<pivote)
            i++;
        while(a[j]>pivote)
            j-- ;
        if(i<=j){
            aux=a[i]; a[i]=a[j]; a[j]=aux; i++; j--; 
        }
    }while(i<=j);
    if(primero<j)QUICKSHORT(a, primero, j);
    if(i<ultimo)QUICKSHORT(a, i, ultimo);
 }
}
