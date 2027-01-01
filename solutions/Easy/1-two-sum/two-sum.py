# Problem: 1. Two Sum
# Difficulty: Easy
# Language: Python 3
# Submitted: 2027-01-01T12:40:30.170Z

class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        pair_idx = {}

        for i, num in enumerate(nums):
            if target - num in pair_idx:
                return [i, pair_idx[target - num]]
            pair_idx[num] = i