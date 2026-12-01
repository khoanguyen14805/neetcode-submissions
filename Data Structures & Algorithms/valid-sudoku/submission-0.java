class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean isValid = true;
        //Check row
        for(int i = 0; i < board.length; i++){
            Set<Character> rowSet = new HashSet<>();
            for(int j = 0; j < board[i].length; j++)
                if(board[i][j] != '.'){
                    isValid = rowSet.add(board[i][j]);
                    if(!isValid)
                        return false;
                }           
            }
        //Check column
        for(int j = 0; j < board[0].length; j++){
            Set<Character> columnSet = new HashSet<>();
            for(int i = 0; i < board.length; i++){
                if(board[i][j] != '.'){
                    isValid = columnSet.add(board[i][j]);
                    if(!isValid)
                        return false;
                }   
            }
        }
        //Check cell
            for(int boxRow = 0; boxRow < Math.sqrt(board.length); boxRow ++){
                for(int boxCol = 0; boxCol < Math.sqrt(board.length); boxCol ++){
                    Set<Character> boxSet = new HashSet<>();
                    for(int i = boxRow * 3; i < boxRow * 3 + 3; i++)
                        for( int j = boxCol * 3; j < boxCol * 3 + 3; j++ ){
                            if(board[i][j] != '.'){
                                isValid = boxSet.add(board[i][j]);
                                if(!isValid)
                                    return false;
                            }   
                        }

                }
            }
    return true;   
    }
}
