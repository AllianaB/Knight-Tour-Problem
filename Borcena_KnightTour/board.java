import javax.swing.*;
import java.awt.image.BufferedImage;
import java.awt.event.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.*;


public class board extends Frame{
	

	private static int Matrix[][];
	private static int xCoordinates[] = new int[66];
	private static int yCoordinates[] = new int[66];
	private static int movenum = 0;
	private static int XCoordinate = -1;
	private static int YCoordinate = -1;
	public static void setYcoordinates(){
		for(int move=1; move<65; move++) {
			for(int i=0; i<8; i++) {
				for(int j=0; j<8; j++) {
					if(Matrix[i][j] == move) {
						yCoordinates[move] = i;
					}
				}
			}
		}
	}

	public static void setXcoordinates(){
		for(int move=1; move<65; move++) {
			for(int i=0; i<8; i++) {
				for(int j=0; j<8; j++) {
					if(Matrix[i][j] == move) {
						xCoordinates[move] = j;
					}
				}
			}
		}
	}



    public static void drawBoard(JFrame frame){
    	knightTour k = new knightTour();

    	Button next = new Button("Next");
    	Button start = new Button("Start");
    	Panel Panel = new Panel();
    	JLabel title = new JLabel("Knight's Tour. Click the start!", SwingConstants.CENTER);

        JPanel panel = new JPanel(){
            @Override
            public void paint(Graphics g){
                boolean white=true;

                //draw board
                for(int i=0; i<8; i++){
                    for(int k=0; k<8; k++){
                        if (white){
                            g.setColor(Color.white);
                        }
                        else{
                            g.setColor(Color.black);
                        }
                        g.fillRect(i*64, k*64, 64, 64);
                        white=!white;

                    }
                    white=!white;
                }

                try {
                	Image img = ImageIO.read(new File("C:\\Users\\allia\\Desktop\\Borcena_KnightTour\\knight-removebg-preview.png").getAbsoluteFile());
                	BufferedImage buffImg = (BufferedImage) img;
                	img = buffImg.getScaledInstance(64, 64, BufferedImage.SCALE_SMOOTH);
					
                	if(movenum>1) {
                		System.out.print("move: " + movenum);
                		System.out.println(" (" + xCoordinates[movenum] + "," + yCoordinates[movenum] + ")");
                		g.drawImage(img, xCoordinates[movenum]*64, yCoordinates[movenum]*64, this);
                	}
					
                	else if(movenum==1){
                		g.drawImage(img,XCoordinate,YCoordinate,this);
                	}
                	else if(movenum>65) {
                		System.exit(0);
                	}
                }
                catch(Exception e) {
                	System.out.println("Error");
                	e.printStackTrace();
                }
				
                for(int i=1; i<movenum; i++) {
                	g.setColor(Color.pink);
                    g.fillOval(xCoordinates[i]*64, yCoordinates[i]*64, 16, 16);
                }


            }
        };
        frame.add(panel);



        panel.addMouseListener(new MouseAdapter() {
        	public void mousePressed(MouseEvent e) {

        		XCoordinate = (e.getX()/64) * 64;
        		YCoordinate = (e.getY()/64) * 64;

        	}
        });


        Panel.setLayout(new GridLayout(1,2));
        Panel.add(start);
        Panel.add(next);

        next.setEnabled(false);



        start.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent b) {
				
				//USAGE: of the overloading method
				//OVERLOAD 1
				knightTour overload = new knightTour();
        		System.out.println("start");
				overload.print(204);
        		frame.repaint();
        		movenum = 1;
        		System.out.println("(" + XCoordinate/64+ "," +YCoordinate/64 + ")");

        		Matrix = k.solveTour(YCoordinate/64,XCoordinate/64).clone();


        		start.setEnabled(false);
        		next.setEnabled(true);
        		title.setText("Knight's Tour. Click next to start <3.");
        	}
        });

        next.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent c) {
				//USAGE: of the overloading method
				//OVERLOAD 2
				knightTour overload = new knightTour();
        		setXcoordinates();
        		setYcoordinates();
        		movenum++;
        		frame.repaint();
        		if(movenum == 64) {
        			next.setEnabled(false);
        			title.setText("Final Move for the knight <3");
					overload.print(0.0);
        		}
        		
        	}
        });
        
        title.setFont(new Font("Roboto", Font.BOLD, 17));
        frame.add(title, "North");
        frame.add(Panel, "South");
    }
   
    public static void main (String[] args){
        JFrame frame = new JFrame();
        frame.setBounds(10,10,550,600);
        drawBoard(frame);




        frame.setDefaultCloseOperation(1);

        frame.setVisible(true);
      
    		 
    }
}