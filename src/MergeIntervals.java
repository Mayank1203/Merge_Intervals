import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    public static void main(String[] args) {

        int[][] intervals = new int[][]{{1,3} , {2,6},{8,10},{12,16}};

        System.out.println(Arrays.deepToString(merge(intervals)));

    }

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> ans = new ArrayList<>();

        int start1 = intervals[0][0];
        int end1 = intervals[0][1];

        for(int i = 1; i<intervals.length; i++){
            int start2 = intervals[i][0];
            int end2 = intervals[i][1];

            if(end1>=start2){
                start1 = Math.min(start1,start2);
                end1 = Math.max(end1,end2);
                continue ;
            }

            ans.add(new int[]{start1,end1});

            start1 = start2 ;
            end1 = end2 ;
        }

        ans.add(new int[]{start1,end1});

        return ans.toArray(new int[ans.size()][]);
    }
}

// Question Link -> https://leetcode.com/problems/merge-intervals/