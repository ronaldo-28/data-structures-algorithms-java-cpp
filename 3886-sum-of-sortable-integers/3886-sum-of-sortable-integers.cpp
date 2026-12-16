class Solution {
public:
    int sortableIntegers(vector<int>& nums) {
        const auto n{size(nums)};
        array<uint, 100000> a;
        size_t m{};
        auto ptr{a.data()};
        for (auto [i, p] : nums | views::adjacent<2> | views::enumerate) {
            if (get<0>(p) > get<1>(p))
                a[m++] = i;
        }
        auto dec{a | views::take(m)};
        
        auto div{[](size_t numer, size_t denom) -> pair<size_t, size_t> {
            return {numer / denom, numer % denom};
        }};
        auto sortable{[&, n, m](size_t k) {
            if (m * k > n)
                return false;
                
            auto parts{nums | views::chunk(k)};
            for (uint prev{~0U}, prev_i{~0U}; auto idx : dec) {
                const auto [i, j]{div(idx, k)};
                if (i == prev_i || j + 1 == k)
                    return false;
                    
                auto&& part{parts[i]};
                if (part.front() < part.back())
                    return false;
                
                if (i) {
                    const auto prev_mx{prev_i + 1 == i ? nums[prev] : parts[i - 1].back()};
                    if (prev_mx > part[j + 1])
                        return false;
                }
                
                if (i + 1 != size(parts) && part[j] > parts[i + 1].front())
                    return false;
                    
                prev = idx;
                prev_i = i;
            }
            return true;
        }};
        
        int ans{};
        for (size_t k{1}; k * k <= n; ++k) {
            const auto [q, r]{div(n, k)};
            if (r)
                continue;
                
            if (sortable(k))
                ans += k;
                
            if (k != q && sortable(q))
                ans += q;
                
        }

        return ans;
    }
};