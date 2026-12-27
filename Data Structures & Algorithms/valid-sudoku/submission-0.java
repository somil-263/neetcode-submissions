class Solution {
    public boolean isValidSudoku(char[][] board) {
        List<Set<Integer>> row = new ArrayList<>();
        List<Set<Integer>> col = new ArrayList<>();
        List<Set<Integer>> box = new ArrayList<>();

        for(int i=0; i<9; i++){
            row.add(new HashSet<>());
            col.add(new HashSet<>());
            box.add(new HashSet<>());
        }

        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                char ch = board[i][j];
                if(ch == '.') continue;

                int num = ch - '0';
                int boxNo = (i/3) * 3 + (j/3);

                if(row.get(i).contains(num) || col.get(j).contains(num) || box.get(boxNo).contains(num)) return false;

                row.get(i).add(num);
                col.get(j).add(num);
                box.get(boxNo).add(num);
            }
        }

        return true;
    }
}
