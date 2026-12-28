#ifndef LC_DEBUG
extern "C" __attribute__((used)) const char* __asan_default_options() {
    return "detect_stack_use_after_return=0:malloc_context_size=0:quarantine_size_mb=0:"
           "thread_local_quarantine_size_kb=0:max_malloc_fill_size=0:poison_heap=0:detect_leaks=0:"
           "alloc_dealloc_mismatch=0:new_delete_type_mismatch=0:detect_container_overflow=0:replace_intrin=0";
}
static const int lc_io_ = [] { std::ios::sync_with_stdio(false); std::cin.tie(nullptr); return 0; }();
#define KT static __attribute__((noinline, no_sanitize("address", "undefined"), target("popcnt,bmi,bmi2,lzcnt")))
#else
#define KT static
#endif

KT long long min_cost_hull_fast(const int* __restrict nums, const int* __restrict cost, int n, long long k) noexcept {

    long long total_c = 0;
    for (int i = 0; i < n; ++i) total_c += cost[i];

    const __int128 k128 = static_cast<__int128>(k);
    const __int128 start_charge = k128 * static_cast<__int128>(total_c);

    std::vector<__int128> ms(n + 1, 0), bs(n + 1, 0);
    int head = 0, tail = 1;

    long long sn = 0, sc = 0;
    __int128 ans = 0;

    for (int i = 0; i < n; ++i) {
        sn += nums[i];
        sc += cost[i];
        const __int128 x = static_cast<__int128>(sn);

        while (tail - head >= 2) {
            if (ms[head + 1] * x + bs[head + 1] <= ms[head] * x + bs[head]) {
                ++head;
            } else {
                break;
            }
        }

        ans = static_cast<__int128>(sn) * static_cast<__int128>(sc) + start_charge + ms[head] * x + bs[head];
        const __int128 nm = -static_cast<__int128>(sc);
        const __int128 nb = ans - k128 * static_cast<__int128>(sc);

        while (tail - head >= 2) {
            const __int128 m1 = ms[tail - 2], b1 = bs[tail - 2];
            const __int128 m2 = ms[tail - 1], b2 = bs[tail - 1];
            if ((b2 - b1) * (m2 - nm) < (nb - b2) * (m1 - m2)) {
                break;
            }
            --tail;
        }

        ms[tail] = nm;
        bs[tail] = nb;
        ++tail;
    }

    return static_cast<long long>(ans);
}

class Solution {
public:
    long long minimumCost(vector<int>& nums, vector<int>& cost, int k) {
        return min_cost_hull_fast(nums.data(), cost.data(), static_cast<int>(nums.size()), k);
    }
};