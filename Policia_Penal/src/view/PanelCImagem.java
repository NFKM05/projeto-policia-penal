package view;

import javax.swing.*;
import java.awt.*;

public class PanelCImagem extends JPanel {

    private Image image;

    public PanelCImagem(String caminhoImagem){
        try{
        image = new ImageIcon(getClass().getResource(caminhoImagem)).getImage();
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, "Erro ao carregar a imagem: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            image = null;
        }
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        if(image != null){
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao carregar a imagem");
        }
    }
}