import pandas as pd

def nth_highest_salary(employee: pd.DataFrame, N: int) -> pd.DataFrame:
    # Step 1: Keep only unique salaries
    unique_salary = employee["salary"].drop_duplicates()

    # Step 2: Check if N is valid and if we have enough unique salaries
    if N <= 0 or len(unique_salary) < N:
        ans = None
    else:
        # Step 3: Get the top N salaries and pick the last one
        ans = unique_salary.nlargest(N).iloc[-1]

    # Step 4: Return the answer in the required table format
    return pd.DataFrame({f'getNthHighestSalary({N})': [ans]})