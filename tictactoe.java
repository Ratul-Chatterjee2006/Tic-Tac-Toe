import java.util.*;
class myexcepion extends Exception
{
    myexcepion(String msg)
    {
        
        super(msg);
    }
    public static void check(char a)throws myexcepion
    {
        if(a!='X' && a!='O')
        {
            throw new myexcepion("##Error you have to input Either X or O");
        }
    }
}
public class tictactoe
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner (System.in);
        char player;
        int choice;
        do
        {
        System.out.println("Welcome To The Game Of Tic-Tac-Toe");
        System.out.println("Press '1' If You Want To Play Against Your Friend");
        System.out.println("Press '2' To Play Against Computer");
        System.out.println("Press '3' To Exit");
        System.out.print("Enter Choice: ");
        try{
        choice=sc.nextInt();
        if(choice<=0 || choice>4)
        {
            System.out.println("Enter a Valid Choice!");
            continue;
        }
        }
        catch(InputMismatchException e)
        {
            System.out.println("Enter A Number between (1-3): "+e);
            sc.next();
            choice=5;
            continue;
            
        }
        if(choice==3)
            break;
        System.out.println("Press 'X' To Play as X ");
        System.out.println("Press 'O' To Play as O");
        System.out.print("Enter Choice: ");
        try{
        player=sc.next().charAt(0);
        player = Character.toUpperCase(player);
        myexcepion.check(player);
        }
        catch(myexcepion m)
        {
            System.out.println(m.getMessage());
            choice=8;
            player='h';
        }
    
        switch(choice)
        {
            case 1:
                Game gam=new Game(player);
                gam.VS_Human();
                break;
            case 2:
                Game game=new Game(player);
                 int k;
                do{
                System.out.println("Press '1' for playing with Computer in Easy Mode ");
                System.out.println("Press '2' for playing Computer in Medium Mode");
                System.out.println("Press '3' for Playing with Computer in Hard Mode");
                System.out.print("Enter Choice: ");
                try{
                k=sc.nextInt();
                }
                catch(InputMismatchException e)
                {
                    System.out.println("Enter A Number between (1-3): "+e.getMessage());
                    k=5;
                }
                }while(k>4 || k<=0);
                if(k==1)
                    System.out.println("*********Human VS AI (Difficulty=Easy) *********");
                else if(k==2)
                    System.out.println("*********Human VS AI (Difficulty=Medium) *********");
                else
                    System.out.println("*********Human VS AI (Difficulty=Hard) *********");
                game.VS_AI(k);
                break;
        }
        }while(choice!=3);

         System.out.println("Thank You For Playing Tic-Tac-Toe.\nHope You have Enjoyed The Game");
        sc.close();
    }
}

class Board
{
private char[][] tic= new char[3][3];
public Board() {
    for(int i=0;i<3;i++)
        for(int j=0;j<3;j++)
            tic[i][j] = ' ';
}

public boolean isempty(int i,int j)
{
    if(tic[i][j]=='X' || tic[i][j]=='O')
    {
        return false;
    }
    return true;
}

public void printboard()
{
    System.out.println("\n   1   2   3");   
    for (int i = 0; i < 3; i++)
    {
        System.out.print((i+1) + "  ");  

        for (int j = 0; j < 3; j++)
        {
            System.out.print(tic[i][j]);  
            if(j < 2) System.out.print(" | "); 
        }

        System.out.println();

        if(i < 2)
            System.out.println("  ---+---+---"); 
    }
    System.out.println();
}
public int checkwin()
{
    for (int i = 0; i < 3; i++) {
        if (tic[i][0] == tic[i][1] && tic[i][1] == tic[i][2] && tic[i][0] != ' ') {
            return (tic[i][0] == 'X') ? 1 : 2;
        }
    }
    for (int j = 0; j < 3; j++) {
        if (tic[0][j] == tic[1][j] && tic[1][j] == tic[2][j] && tic[0][j] != ' ') {
            return (tic[0][j] == 'X') ? 1 : 2;
        }
    }
    if (tic[0][0] == tic[1][1] && tic[1][1] == tic[2][2] && tic[0][0] != ' ') {
        return (tic[0][0] == 'X') ? 1 : 2;
    }
    if (tic[0][2] == tic[1][1] && tic[1][1] == tic[2][0] && tic[0][2] != ' ') {
        return (tic[0][2] == 'X') ? 1 : 2;
    }
    return 0;
}


public boolean checkdraw()
{
    int draw=0;
        for(int i=0;i<3;i++)
    {
        for(int j=0;j<3;j++)
        {
            if(!isempty(i,j))
                draw++;
        }
    }
    if(draw==9)
       return true;
    else
        return false;
}
public void Placesymbol(int i,int j,char a)
{
   
    if(!isempty(i, j))
    {
        System.out.println("The Place is Already Occupied.Enter an unoccupieed place");
        return;
    }
    tic[i][j]=a;
}
public void forceplace(int i,int j,char c)
{
    tic[i][j]=c;
}
}

class Game
{
    private Board board;
    private player Play;
    private char currentplayer;
    Game(char a)
    {
        currentplayer=a;
        board=new Board();
        Play=new player();
        Play.setboard(board);
        Play.starting(currentplayer);
    }

    public void VS_Human()
    {
        System.out.println("******* Human VS Human ************");
        board.printboard();
        int winner=0;
        while(winner==0)
        {
            System.out.println("\nPlayer 1 ( "+Play.player1Symbol()+" ) Turn:");
            Play.human1();
            board.printboard();
            winner=board.checkwin();
            if(winner!=0)
            {
                break;
            }
            if(board.checkdraw())
            {
                System.out.println("Game Over\nResult: Draw");
                return;
            }
            System.out.println("\nPlayer 2 ( "+Play.player2Symbol()+" ) Turn:");
            Play.human2();
            board.printboard();
            winner=board.checkwin();
        }
        if(winner==1)
        {
        System.out.println("Game Over\n Result: X Wins");
        }
        else if(winner==2)
        {
        System.out.println("Game Over\n Result: O Wins");
        } 
    }
    public void VS_AI(int k)
    {
            board.printboard();
            int winner=0;
            while(winner==0)
            {
            System.out.println("\nPlayer 1 ( "+Play.player1Symbol()+" ) Turn:");
            Play.human1();
            board.printboard();
            winner=board.checkwin();
            if(winner!=0)
            {
                break;
            }
            if(board.checkdraw())
            {
                System.out.println("Game Over\nResult: Draw");
                return;
            }
            if(k==1)
                Play.aieasy();
            else if(k==2)
                Play.aimedium();
            else if(k==3)
                Play.aihard();
            System.out.println("Computer Places its Move!");
            board.printboard();
            winner=board.checkwin();
         }
         if (winner == 1) {
        if (Play.player1Symbol() == 'X')
            System.out.println("Game Over\nResult: YOU beat the Computer!");
        else
            System.out.println("Game Over\nResult: Computer beats YOU!");
        }
         else if (winner == 2) {
        if (Play.player1Symbol() == 'O')
            System.out.println("Game Over\nResult: YOU beat the Computer!");
        else
            System.out.println("Game Over\nResult: Computer beats YOU!");
         }

    }
}

class player
{
    private char player1,player2;
    private Board board;
    public void setboard(Board b)
    {
        this.board=b;
    }
    public void starting(char b)
    {
        player1=b;
        if(player1=='X')
        {
            player2='O';
        }
        else
        {
            player2='X';
        }
    }

    public void human1()
    {
        int row,col,check=0;
        
        Scanner gg=new Scanner(System.in);
        System.out.println("Enter The Row and Column where you want to place your symbol:");
        do{
           try{
            System.out.print("Row:  ");
            row=gg.nextInt();
            System.out.print("\nColumn:  ");
            col=gg.nextInt();
            check=0;
            if(row>=4 || col>=4 || row<=0 || col<=0)
            {
                System.out.println("Enter A Valid Input!");
                check=1;
            }
            else if(!board.isempty(row-1,col-1))
            {
                System.out.println("Wrong Move Place is already Occupied!");
                check=1;
            }
        }
        catch(InputMismatchException e)
           {
                 System.out.println("Enter A Number between (1-3): "+e);
                 gg.next();
                 row=-1;
                 col=-1;
                check=1;
           }
        }while(check!=0);
        board.Placesymbol(row-1, col-1,player1);

    }
    public void human2()
    {
         int row,col,check=0;
        
        Scanner gg=new Scanner(System.in);
        System.out.println("Enter The Row and Column where you want to place your symbol:");
        do{
            try{
            System.out.print("Row:  ");
            row=gg.nextInt();
            System.out.print("\nColumn:  ");
            col=gg.nextInt();
            check=0;
            if(row>=4 || col>=4 || row<=0 || col<=0)
            {
                System.out.println("Enter A Valid Input!");
                check=1;
            }
            else if(!board.isempty(row-1,col-1))
            {
                System.out.println("Wrong Move Place is already Occupied!");
                check=1;
            }
        }
        catch(InputMismatchException e)
           {
                 System.out.println("Enter A Number between (1-3): "+e);
                 gg.next();
                 row=-1;
                 col=-1;
                check=1;
           }
        }while(check!=0);
        board.Placesymbol(row-1, col-1,player2);
    }
    public char player1Symbol() {
    return player1;
    }

    public char player2Symbol() {
    return player2;
    }

    public void aieasy()
    {
        Random rand=new Random();
        int row,col;
        do{
            row=rand.nextInt(3);
            col=rand.nextInt(3);
        }while(!board.isempty(row, col));
        board.Placesymbol(row, col, player2);
    }
    public void aimedium()
    {
        int row=-1,col=-1;
        boolean movemade=false;

        for(int i=0;i<3&&!movemade;i++)
        {
            for(int j=0;j<3&&!movemade;j++)
            {
                if (board.isempty(i, j)) {
                board.forceplace(i, j, player2);
                if (check() == 2) { 
                    movemade = true; 
                    break;
                } else {
                    board.forceplace(i, j, ' ');
                }
            }
            }
        }

        if(!movemade)
        {
            for(int i=0;i<3 &&!movemade;i++)
            {
                for(int j=0;j<3&&!movemade;j++)
                {
                    if(board.isempty(i, j))
                    {
                        board.forceplace(i, j, player1);
                        if(check()==1)
                        {
                            board.forceplace(i, j, player2);
                            movemade=true;
                            break;
                        }else
                        {
                            board.forceplace(i, j,' ');
                        }
                    }
                }
            }
        }

        if(!movemade)
        {
        Random rand=new Random();
        do{
            row=rand.nextInt(3);
            col=rand.nextInt(3);
        }while(!board.isempty(row, col));
        board.Placesymbol(row, col, player2);
        }
    }
    public void aihard()
    {
         int bestVal = -1000;
    int bestRow = -1;
    int bestCol = -1;

    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board.isempty(i, j)) {
                board.forceplace(i, j, player2);

                int moveVal = minimax(false);

                board.forceplace(i, j, ' ');

                if (moveVal > bestVal) {
                    bestVal = moveVal;
                    bestRow = i;
                    bestCol = j;
                }
            }
        }
    }

    board.Placesymbol(bestRow, bestCol, player2);
    }
    private int check()
    {
        int win=0;
        win=board.checkwin();
        if (win == 1) {
        if (player1Symbol() == 'X')
            return 1;
        else
            return 2;
        }
        else if (win== 2) {
        if (player1Symbol() == 'O')
           return 1;
        else
            return 2;
        }
        return 0;
    }
    private int evaluate() {
    int win = board.checkwin();

    
    if (win == 1 && player1 == 'X') return -10;
    if (win == 2 && player1 == 'O') return -10;

    if (win == 1 && player1 == 'O') return 10;
    if (win == 2 && player1 == 'X') return 10;

    return 0;
}
private int minimax(boolean isMax) {
    int score = evaluate();

   
    if (score == 10 || score == -10)
        return score;

    if (board.checkdraw())
        return 0;

    if (isMax) { 
        int best = -1000;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board.isempty(i, j)) {
                    board.forceplace(i, j, player2);
                    best = Math.max(best, minimax(false));
                    board.forceplace(i, j, ' ');
                }
            }
        }
        return best;
    } else { 
        int best = 1000;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board.isempty(i, j)) {
                    board.forceplace(i, j, player1);
                    best = Math.min(best, minimax(true));
                    board.forceplace(i, j, ' ');
                }
            }
        }
        return best;
    }
}

}
