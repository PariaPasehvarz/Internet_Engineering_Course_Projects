package ir.ac.ut.ece.ie.dynamiccontentserver;

import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.repository.ArticleRepository;
import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class DynamicContentServer {
	public void start() throws IOException {
		ServerSocket serverSocket = new ServerSocket(9092);
		Socket socket;
		while ((socket = serverSocket.accept()) != null) {
			BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			String readLine = reader.readLine();
			if (readLine == null) continue;

			String methodType = readLine.split(" ")[0];
			String fullPath = getFullPath(readLine);
			String pageName = getPageName(fullPath);
			Map<String, String> params = new HashMap<>();

			if (methodType.equals("POST")) {
				int contentLength = 0;
				String headerLine;
				while (!(headerLine = reader.readLine()).isEmpty()) {
					if (headerLine.startsWith("Content-Length:")) {
						contentLength = Integer.parseInt(headerLine.split(":")[1].trim());
					}
				}

				char[] bodyChars = new char[contentLength];
				reader.read(bodyChars, 0, contentLength);
				String body = new String(bodyChars);

				params = parseQueryString(body);
			} else {
				params = getParameters(fullPath);
			}

			try {
				Class<?> c = Class.forName("ir.ac.ut.ece.ie.dynamiccontentserver." + pageName);
				Object page = c.getDeclaredConstructor().newInstance();
				Method method = c.getMethod("pageBody", Map.class);
				byte[] data = (byte[]) method.invoke(page, params);

				String header = "HTTP/1.1 200 OK \r\n"
						+ "Content-Type: text/html\r\n"
						+ "Content-Length: " + data.length + "\r\n\r\n";

				socket.getOutputStream().write(header.getBytes());
				socket.getOutputStream().write(data);
			} catch (Exception e) {
				e.printStackTrace();
				String header = "HTTP/1.1 404 Page Not Found\r\n\r\n";
				socket.getOutputStream().write(header.getBytes());
			}
			socket.getOutputStream().flush();
			socket.close();
		}
		serverSocket.close();
	}

	private Map<String, String> parseQueryString(String query) {
		Map<String, String> params = new HashMap<>();
		if (query == null || query.isEmpty()) return params;

		String[] pairs = query.split("&");
		for (String pair : pairs) {
			String[] kv = pair.split("=");
			if (kv.length > 1) {
				try {
					String key = URLDecoder.decode(kv[0], StandardCharsets.UTF_8.name());
					String value = URLDecoder.decode(kv[1], StandardCharsets.UTF_8.name());

					if (params.containsKey(key)) {
						params.put(key, params.get(key) + "," + value);
					} else {
						params.put(key, value);
					}
				} catch (UnsupportedEncodingException e) {
					e.printStackTrace();
				}
			}
		}
		return params;
	}

	private String getFullPath(String readLine) {
		StringTokenizer tokenizer = new StringTokenizer(readLine, " ");
		tokenizer.nextToken();
		return tokenizer.nextToken().substring(1);
	}

	private String getPageName(String fullPath) {
		return fullPath.contains("?") ? fullPath.split("\\?")[0] : fullPath;
	}

	private Map<String, String> getParameters(String fullPath) {
		if (fullPath.contains("?")) {
			return parseQueryString(fullPath.split("\\?")[1]);
		}
		return new HashMap<>();
	}

	public static void main(String[] args) throws IOException {
		DynamicContentServer dcs = new DynamicContentServer();
		dcs.start();
	}
}
