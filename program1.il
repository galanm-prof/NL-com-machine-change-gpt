fun findLeast( input:loutput:r ):
{pre: size of l is greater than 0 }
if(size(l)>1):m=findLeast(rest(l));if(l[1]<m):r=l[1];else:r=m;endifelse:r=l[1];endifreturnr;
{post: r is the least element in l }
endfun

fun remove( input:m,loutput:r ):
{pre: m is an element of l }
if(size(l)==1):r=[];else:if(m==l[1]):r=rest(l);else:k=remove(m,rest(l));r=append([l[1]],k);endifendifreturnr;
{post: r results from removing one occurrence of m in l }
endfun

fun ord( input:loutput:r ):
{pre: }
if(size(l)==0):r=[];else:m=findLeast(l);z=remove(m,l);o=ord(z);r=append([m],o);endifreturnr;
{post: r only contains the elements of l in increasing order }
endfun

ls=[1,4,3,5,2];o=ord(ls);
