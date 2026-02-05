package com.rohan.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AnimatedTicTacToe extends JFrame {

    private Cell[][] cells = new Cell[3][3];
    private boolean xTurn = true;
    private JLabel status;

    public AnimatedTicTacToe() {
        setTitle("Animated Tic Tac Toe");
        setSize(360,420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel board = new JPanel(new GridLayout(3,3,5,5));
        board.setBackground(new Color(40,40,40));
        board.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        for(int r=0;r<3;r++){
            for(int c=0;c<3;c++){
                cells[r][c] = new Cell();
                board.add(cells[r][c]);
            }
        }

        status = new JLabel("Player X Turn",SwingConstants.CENTER);
        status.setFont(new Font("Arial",Font.BOLD,18));
        status.setForeground(Color.WHITE);
        status.setOpaque(true);
        status.setBackground(new Color(30,30,30));

        JButton reset = new JButton("Restart");
        reset.addActionListener(e -> resetGame());

        add(status,BorderLayout.NORTH);
        add(board,BorderLayout.CENTER);
        add(reset,BorderLayout.SOUTH);

        getContentPane().setBackground(new Color(30,30,30));
        setVisible(true);
    }

    // ---------- CELL CLASS ----------
    class Cell extends JButton {
        float hue = 0;
        Timer anim;

        Cell(){
            setFont(new Font("Arial",Font.BOLD,48));
            setFocusPainted(false);
            setBackground(new Color(70,70,70));
            setForeground(Color.WHITE);

            addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    if(getText().equals(""))
                        setBackground(new Color(90,90,90));
                }
                public void mouseExited(MouseEvent e){
                    if(getText().equals(""))
                        setBackground(new Color(70,70,70));
                }
            });

            addActionListener(e -> makeMove(this));
        }

        void animatePlacement(){
            hue = 0;
            anim = new Timer(15, e -> {
                hue += 0.02;
                setBackground(Color.getHSBColor(hue,0.5f,0.9f));
                if(hue >= 0.5) {
                    anim.stop();
                    setBackground(new Color(100,100,100));
                }
            });
            anim.start();
        }
    }

    // ---------- GAME LOGIC ----------
    private void makeMove(Cell cell){
        if(!cell.getText().equals("")) return;

        cell.setText(xTurn ? "X" : "O");
        cell.animatePlacement();

        if(checkWin()){
            status.setText("Player " + cell.getText() + " Wins!");
            highlightWin();
            disableBoard();
        }
        else if(checkDraw()){
            status.setText("Draw!");
        }
        else{
            xTurn = !xTurn;
            status.setText("Player " + (xTurn?"X":"O") + " Turn");
        }
    }

    private boolean checkDraw(){
        for(Cell[] row:cells)
            for(Cell c:row)
                if(c.getText().equals(""))
                    return false;
        return true;
    }

    private boolean checkWin(){
        String[][] t = new String[3][3];
        for(int r=0;r<3;r++)
            for(int c=0;c<3;c++)
                t[r][c] = cells[r][c].getText();

        for(int i=0;i<3;i++){
            if(!t[i][0].equals("") && t[i][0].equals(t[i][1]) && t[i][1].equals(t[i][2])) return true;
            if(!t[0][i].equals("") && t[0][i].equals(t[1][i]) && t[1][i].equals(t[2][i])) return true;
        }

        if(!t[0][0].equals("") && t[0][0].equals(t[1][1]) && t[1][1].equals(t[2][2])) return true;
        if(!t[0][2].equals("") && t[0][2].equals(t[1][1]) && t[1][1].equals(t[2][0])) return true;

        return false;
    }

    private void highlightWin(){
        // simple glow animation for all filled cells
        Timer glow = new Timer(50,null);
        glow.addActionListener(e->{
            for(Cell[] row:cells)
                for(Cell c:row)
                    if(!c.getText().equals(""))
                        c.setBackground(new Color(0,150,0));
        });
        glow.setRepeats(false);
        glow.start();
    }

    private void disableBoard(){
        for(Cell[] row:cells)
            for(Cell c:row)
                c.setEnabled(false);
    }

    private void resetGame(){
        Timer fade = new Timer(10,null);
        fade.addActionListener(e->{
            for(Cell[] row:cells)
                for(Cell c:row){
                    c.setText("");
                    c.setEnabled(true);
                    c.setBackground(new Color(70,70,70));
                }
            xTurn=true;
            status.setText("Player X Turn");
            fade.stop();
        });
        fade.start();
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(AnimatedTicTacToe::new);
    }
}

