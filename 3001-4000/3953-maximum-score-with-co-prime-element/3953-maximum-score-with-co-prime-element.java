class Solution {
    public int maxScore(int[] nums, int maxVal) {
        int n = nums.length;

        int maxNum = 0;
        for(int x : nums)
            {
                if(x > maxNum)
                    maxNum = x;
            }
        int max = Math.max(maxVal , maxNum);

        int[] count = new int[max+1];
        for(int x : nums)
            {
                count[x]++;
            }

        int[] m = new int[max+1];

        for(int d = 1;d<=max;d++)
            {
                for(int k=d;k<=max;k+=d)
                    {
                        m[d] += count[k];
                    }
            }

        int[] spf = new int[max+1];

        for(int i=2;i<=max;i++)
            {
                spf[i] = i;
            }

        for(int i=2;i*i <= max ;i++)
            {
                if(spf[i] == i)
                {
                    for(int j=i*i;j<=max;j+=i)
                        {
                            if(spf[j] == j)
                                spf[j] = i;
                        }
                }
            }
        int low = -n;
        int high = max;
        int best = low;

        while(low <= high)
            {
                int mid = low + (high - low)/2;
                
                if(isValid(mid,count,m,n,maxVal,max,spf))
                {
                    best = mid;
                    low = mid+1;
                }
                else
                    high = mid - 1;
            }

        return best;
    }

    public boolean isValid(int t , int[] count , int[] m , int n , int maxVal , int max , int[] spf)
    {

        int startV = Math.max(1,t);

        for(int v = startV;v<=max;v++)
            {
                if(count[v] == 0 && v > maxVal)
                    continue;

                List<Integer> primes = getPrimeFactors(v,spf);
                int elementsSharingFactor = findConflict(primes,0,1,0,m,max);

                int cost = 0;

                if(v == 1)
                {
                    if(count[v] > 0)
                        cost = 0;
                    else
                        cost = 1;
                }
                else
                {
                    if(count[v] > 0)
                        cost = elementsSharingFactor - 1;
                    else
                        cost = Math.max(1,elementsSharingFactor);
                }
                if(v - cost >= t)
                    return true;
            }
        return false;
        
    }

    public int findConflict(List<Integer> primes , int idx , int currProd , int primesUsedCount , int[] m , int max)
    {
      if(idx == primes.size())
      {
        if(primesUsedCount == 0)
            return 0;

        if(primesUsedCount % 2 == 1)
        return m[currProd];
        else
            return -1 * m[currProd];
      }

        int conflicts = findConflict(primes,idx+1,currProd ,primesUsedCount , m ,max);
        long nextProd = (long) currProd * primes.get(idx);
        if(nextProd <= max)
            conflicts += findConflict(primes,idx+1,(int) nextProd , primesUsedCount+1,m,max);

        return conflicts;
    }

    public List<Integer> getPrimeFactors(int v , int[] spf)
    {
        List<Integer> factors = new ArrayList<>();

        while(v > 1)
            {
                int p = spf[v];
                factors.add(p);
                while(v%p==0)
                    v/=p;
            }

        return factors;
    }

}