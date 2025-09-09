import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteSocket {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 12345);
             PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {

            String mensagem;
            while (true) {
                System.out.print("Digite uma mensagem (ou 'sair' para encerrar): ");
                mensagem = teclado.readLine();
                saida.println(mensagem);
                String resposta = entrada.readLine();
                System.out.println("Resposta: " + resposta);
                if ("sair".equalsIgnoreCase(mensagem)) {
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}