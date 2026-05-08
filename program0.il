fun sum(input: l  output: r):
    { pre:  }
       k = 0; i = 0;
       while (i < size(l)):
          { inv: i belongs to [0,size(l)] and
                 k is the sum of all elements in a prefix of l of size i }
          k = k + l[i + 1]; i = i + 1;
       endwhile
       r = k;
       return r;
    { post: r is the sum of all elements in l }
endfun

fun fact( input:n,i,koutput:r ):
{pre: n >= 0 and 0<=i<=n and k is the factorial of i}
if(n==i):r=k;else:i=i+1;k=k*i;r=fact(n,i,k);endifreturnr;
{post: r is the factorial of n  }
endfun

fun remove( input:m,loutput:r ):
{pre: m is an element of l }
i=1;r=[];j=0;while(noti==j):{inv: r is a prefix of l of size i - 1 and r does not contain m }if(notm==l[i]):r=append(r,[l[i]]);else:j=i;endifi=i+1;endwhile{ass: r is a prefix of l of size j-1 and l[j] == m}while(i<nori==n):{inv: r is a prefix of l of size j-1 and r[i] == l[i] for i in [j+1,i] }r=append(r,[l[i]]);i=i+1;endwhilereturnr;
{post: r results from removing the first occurrence of m in l }
endfun

ls=[5,1,2,5,4,3];rs=remove(2,ls);fs=fact(sum(ls));
