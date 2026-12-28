// I_A_W
#ifdef LC_DEBUG
#define KN static
#define KT static
#else
#define KN __attribute__((noinline, no_sanitize("address", "undefined"))) static
#define KT __attribute__((noinline, no_sanitize("address", "undefined"), target("popcnt,bmi,bmi2,lzcnt,avx2"))) static
#endif

static unsigned long long vis2060[(41 * 41 * 20001 + 63) / 64];
static int stk_i[1 << 20], stk_j[1 << 20], stk_d[1 << 20];
static int tch2060[1 << 20];

KN bool kern(const char* a, int n1, const char* b, int n2) {
    auto* vis = vis2060;
    int sp = 0, nt = 0;
    bool res = false;

#define ID2060(i,j,d) (((i)*41+(j))*20001+(d)+10000)
#define PUSH2060(i,j,d) do { \
    if ((d)+mx1[i]<mn2[j] || (d)+mn1[i]>mx2[j]) break; \
    int id_=ID2060(i,j,d); \
    unsigned long long mask_=1ULL<<(id_&63); \
    if (!(vis[id_>>6]&mask_)) { \
        vis[id_>>6]|=mask_; \
        tch2060[nt++]=id_; \
        stk_i[sp]=i; stk_j[sp]=j; stk_d[sp]=d; ++sp; \
    } \
} while(0)

    int mn1[42],mx1[42],mn2[42],mx2[42];

    for (int pass=0;pass<2;++pass) {
        const char* s=pass?b:a;
        int n=pass?n2:n1;
        int* mn=pass?mn2:mn1;
        int* mx=pass?mx2:mx1;

        mn[n]=mx[n]=0;

        for (int i=n-1;i>=0;--i) {
            if (s[i]<'1'||s[i]>'9') {
                mn[i]=mn[i+1]+1;
                mx[i]=mx[i+1]+1;
                continue;
            }

            int e=i,sum=0,val=0;
            while (e<n&&s[e]>='1'&&s[e]<='9') {
                sum+=s[e]-'0';
                val=val*10+s[e]-'0';
                ++e;
            }

            mn[i]=mn[e]+sum;
            mx[i]=mx[e]+val;
        }
    }

    PUSH2060(0,0,0);

    while (sp) {
        --sp;
        int i=stk_i[sp],j=stk_j[sp],d=stk_d[sp];

        if (i==n1&&j==n2) {
            if (!d) {
                res=true;
                break;
            }
            continue;
        }

        if (i<n1&&a[i]>='1'&&a[i]<='9') {
            int v=0;
            for (int k=i;k<n1&&k<i+3&&a[k]>='1'&&a[k]<='9';++k) {
                v=v*10+a[k]-'0';
                PUSH2060(k+1,j,d+v);
            }
        }
        else if (j<n2&&b[j]>='1'&&b[j]<='9') {
            int v=0;
            for (int k=j;k<n2&&k<j+3&&b[k]>='1'&&b[k]<='9';++k) {
                v=v*10+b[k]-'0';
                PUSH2060(i,k+1,d-v);
            }
        }
        else if (d>0) {
            if (j<n2) PUSH2060(i,j+1,d-1);
        }
        else if (d<0) {
            if (i<n1) PUSH2060(i+1,j,d+1);
        }
        else if (i<n1&&j<n2&&a[i]==b[j]) {
            PUSH2060(i+1,j+1,0);
        }
    }

    for (int t=0;t<nt;++t)
        vis[tch2060[t]>>6]=0;

#undef PUSH2060
#undef ID2060

    return res;
}

class Solution {
public:
    bool possiblyEquals(string s1,string s2) {
        return kern(s1.data(),(int)s1.size(),s2.data(),(int)s2.size());
    }
};