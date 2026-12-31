def count_pairs(n: int) -> int:
    """
    n: int

    Returns int: how many times `count += 1` runs.
    """
    return n * (n - 1) // 2
