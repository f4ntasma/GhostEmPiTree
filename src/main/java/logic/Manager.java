package logic;

import java.io.IOException;
import java.io.InputStream;

public class Manager {
    private Process process = null;

    public void play(String videoId) throws IOException{
        detener();

        String url = "https://www.youtube.com/watch?v=" + videoId;
        String command = "yt-dlp  -f bestaudio -q -o - \"" + url + "\" | mpv.com - --no-video";
        ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", command);
        //pb.redirectOutput(ProcessBuilder.Redirect.DISCARD);
        //pb.redirectError(ProcessBuilder.Redirect.DISCARD);

        pb.redirectErrorStream(true);
        process = pb.start();

        startThread(process.getInputStream());
    }

    public void detener(){
        if (process != null && process.isAlive()){
            process.descendants().forEach(ProcessHandle::destroyForcibly);
            process.destroyForcibly();
        }
        try {
            // /F = Forzar cierre | /IM = proceso | /T = Matar hijos
            Runtime.getRuntime().exec("taskkill /F /IM mpv.exe /T");
            Runtime.getRuntime().exec("taskkill /F /IM yt-dlp.exe /T");
        } catch (Exception e) {

        }
    }

    private void startThread(InputStream inputStream){
        new Thread(()->{
            try{
                StringBuilder buffer = new StringBuilder();
                int m;
                while ((m = inputStream.read()) != -1){
                    if (m == '\r' || m == '\n'){
                        String lineMpv = buffer.toString();
                        buffer.setLength(0);
                        if (lineMpv.contains("A: ")){
                            String varVisual = constructGrafic(lineMpv);
                            System.out.print("\r" + varVisual);
                        }
                    }else {
                        buffer.append((char) m);
                    }
                }
            }catch (Exception e){

            }
        }).start();
    }

    private String constructGrafic(String lineMpv){
        try {
            int inicioPorcentaje = lineMpv.indexOf('(') + 1;
            int finPorcentaje = lineMpv.indexOf('%');

            if (inicioPorcentaje > 0 && finPorcentaje > inicioPorcentaje) {
                int porcentaje = Integer.parseInt(lineMpv.substring(inicioPorcentaje, finPorcentaje).trim());
                String tiempo = lineMpv.substring(lineMpv.indexOf("A:") + 2, inicioPorcentaje - 1).trim();

                int longitudTotalBarra = 30;
                int progresoActual = (porcentaje * longitudTotalBarra) / 100;

                StringBuilder barra = new StringBuilder("▶ [");
                for (int i = 0; i < longitudTotalBarra; i++) {
                    if (i < progresoActual) barra.append("█");
                    else if (i == progresoActual) barra.append("O");
                    else barra.append("─");
                }
                barra.append("] ").append(tiempo);
                return barra.toString() + "          ";
            }
        } catch (Exception e) {

        }
        return lineMpv.trim();
    }
}
