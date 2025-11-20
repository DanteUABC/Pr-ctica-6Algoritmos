package ordenamiento;

public class MetodosOrdenamiento 
{
    long operaciones = 0;
    public MetodosOrdenamiento()
    {    
    }
    
    public void insertionSort(float a[], int n)
    {
        float aux;
        int j;
        for(int i = 1; i < n; i++)
        {
            aux = a[i];
            j = i-1;
            while(j >= 0 && aux < a[j])
            {
                a[j+1] = a[j];
                j--;
            }
            a[j+1] = aux;
        }
    }
    
    public void selectionSort(float a[], int n)
    {
        float menor, aux;
        int posMenor, j;
        for(int i = 0; i < n; i++)
        {
            menor = a[i];
            posMenor = i;
            for(j = i; j < n; j++)
                if(menor > a[j])
                {
                    menor = a[j];
                    posMenor = j;
                }
            aux = a[i];
            a[i] = a[posMenor];
            a[posMenor] = aux;
        }
    }
    
    public void shellSort(float a[], int n)
    {
        int inter, i;
        float aux;
        boolean band;
        
        inter = n+1;
        while(inter > 1)
        {
            inter /= 2;
            band = true;
            while(band)
            {
                band = false;
                i = 0;
                while((i+inter)<= n-1)
                {
                    if(a[i] > a[i+inter])
                    {
                        aux = a[i];
                        a[i] = a[i+inter];
                        a[i+inter] = aux;
                        band = true;
                    }
                    i++;
                }
            }
        }
    }
    
    public void quickSort(float a[], int ini, int fin)
    {
        int pos, izq, der;
        float aux; // float
        boolean band;
        
        izq = ini;
        der = fin-1;
        pos = ini;
        band = true;
        
        while(band)
        {
            band = false;
            while(a[pos] <= a[der] && pos != der)
                der--;
            if(pos != der)
            {
                aux = a[pos];
                a[pos] = a[der];
                a[der] = aux;
                pos = der;
            }
            while(a[pos] >= a[izq] && pos != izq)
                izq++;
            if(pos != izq)
            {
                band = true;
                aux = a[pos];
                a[pos] = a[izq];
                a[izq] = aux;
                pos = izq;
            }
        }
        if((pos-1) > ini)
            quickSort(a, ini, pos-1);
        if(fin > (pos+1))
            quickSort(a, pos+1, fin);
    }
    
    public void mergeSort(float a[], int n)
    {
        if(n <= 1)
            return;
        int centro = n / 2;
        float[] arregloIzquierdo = new float[centro];
        float[] arregloDerecho = new float[n - centro];
        
        int j = 0;
        
        for(int i = 0; i < n; i++)
            if(i < centro)
                arregloIzquierdo[i] = a[i];
            else
            {
                arregloDerecho[j] = a[i];
                j++;
            }
        mergeSort(arregloIzquierdo, arregloIzquierdo.length);
        mergeSort(arregloDerecho, arregloDerecho.length);
        merge(arregloIzquierdo, arregloDerecho, a);
    }
    
    public void merge(float aIzquierdo[], float aDerecho[], float a[])
    {
        int ladoIzquierdo = a.length / 2;
        int ladoDerecho = a.length - ladoIzquierdo;
        int indiceArregloOriginal = 0, indiceArregloIzquierdo = 0, indiceArregloDerecho = 0;
        
        while(indiceArregloIzquierdo < ladoIzquierdo && indiceArregloDerecho < ladoDerecho)
            if(aIzquierdo[indiceArregloIzquierdo] < aDerecho[indiceArregloDerecho])
            {
                a[indiceArregloOriginal] = aIzquierdo[indiceArregloIzquierdo];
                indiceArregloOriginal++;
                indiceArregloIzquierdo++;
            }
            else
            {
                a[indiceArregloOriginal] = aDerecho[indiceArregloDerecho];
                indiceArregloOriginal++;
                indiceArregloDerecho++;
            }
        while(indiceArregloIzquierdo < ladoIzquierdo)
        {
            a[indiceArregloOriginal] = aIzquierdo[indiceArregloIzquierdo];
            indiceArregloOriginal++;
            indiceArregloIzquierdo++;
        }
        while(indiceArregloDerecho < ladoDerecho)
        {
            a[indiceArregloOriginal] = aDerecho[indiceArregloDerecho];
            indiceArregloOriginal++;
            indiceArregloDerecho++;
        }
    }
        
    public int busquedaBinaria(int a[], int n, int x)
    {
        int indice = -1, cen, izq = 0, der = n-1;
        boolean band = false;
        while(izq <= der && !band)
        {
            cen = (izq+der)/2;
            if(x == a[cen])
            {
                indice = cen;
                band = true;
            }
            else
                if(x > a[cen])
                    izq = cen + 1;
                else
                    der = cen - 1;
        }
        if(band == true)
            return indice;
        else
            return -1;
    }

    public void radixSort(float[] a) {
        int n = a.length;
        if (n <= 1) return;

        float[] neg = new float[n];
        float[] pos = new float[n];
        int negCount = 0;
        int posCount = 0;
        
        for (float val : a) {
            if (val < 0) {
                neg[negCount++] = val;
            } else {
                pos[posCount++] = val;
            }
        }

        if (posCount > 0) {
            int[] posBits = new int[posCount];
            for (int i = 0; i < posCount; i++) {
                posBits[i] = Float.floatToIntBits(pos[i]);
            }
            radixSortInt(posBits);
            for (int i = 0; i < posCount; i++) {
                pos[i] = Float.intBitsToFloat(posBits[i]);
            }
        }
        
        if (negCount > 0) {
            int[] negBits = new int[negCount];
            for (int i = 0; i < negCount; i++) {
                negBits[i] = Float.floatToIntBits(neg[i]);
            }
            radixSortInt(negBits);
            for (int i = 0; i < negCount; i++) {
                neg[i] = Float.intBitsToFloat(negBits[i]);
            }
        }
        
        int i = 0;
        for (int j = negCount - 1; j >= 0; j--) {
            a[i++] = neg[j];
            operaciones++;
        }
        for (int j = 0; j < posCount; j++) {
            a[i++] = pos[j];
            operaciones++;
        }
    }

    private void radixSortInt(int[] a) {
        int n = a.length;
        if (n <= 1) return;

        int[] b = new int[n];
        
        for (int shift = 0; shift < 32; shift += 8) {
            int[] count = new int[256];

            for (int val : a) {
                int digit = (val >> shift) & 0xFF;
                count[digit]++;
                operaciones++;
            }

            for (int j = 1; j < 256; j++) {
                count[j] += count[j - 1];
                operaciones++;
            }

            for (int j = n - 1; j >= 0; j--) {
                int digit = (a[j] >> shift) & 0xFF;
                int pos = count[digit] - 1;
                b[pos] = a[j];
                count[digit]--;
                operaciones++;
            }

            for (int j = 0; j < n; j++) {
                a[j] = b[j];
                operaciones++;
            }
        }
    }
    
    
    
    public void mostrarArreglo(int a[])
    {
        for(int i = 0; i < a.length; i++)
            System.out.println(a[i]);
    }
}