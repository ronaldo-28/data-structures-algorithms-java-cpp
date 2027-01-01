import pandas as pd

def nth_highest_salary(employee: pd.DataFrame, N: int) -> pd.DataFrame:
    df = employee['salary'].drop_duplicates()
    df = df.sort_values(ascending = False)
    if ((len(df) < N) | (N <= 0 ) ): 
        return pd.DataFrame({f'getNthHighestSalary({N})' : [None]}) 
    else : 
        return pd.DataFrame({f'getNthHighestSalary({N})' : [df.iloc[N-1]]}) 