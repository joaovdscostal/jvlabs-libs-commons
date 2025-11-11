package br.com.jvlabs.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/**
 * Utilitários para criptografia, geração de hash e senhas.
 *
 * <p>Esta classe fornece métodos para:</p>
 * <ul>
 *   <li>Geração de hash MD5</li>
 *   <li>Geração de senhas aleatórias seguras</li>
 *   <li>Utilitários de senha padrão</li>
 * </ul>
 *
 * <p><strong>Nota de Segurança:</strong> MD5 não é considerado seguro para armazenamento
 * de senhas em produção. Para casos de uso em produção, considere usar algoritmos mais
 * seguros como BCrypt, Argon2 ou PBKDF2.</p>
 *
 * <p><strong>Compatibilidade:</strong> Java 8+</p>
 *
 * @author JV Labs
 * @version 0.0.1
 * @since 0.0.1
 */
public class EncryptionUtils {

	private static final String SENHA_PADRAO = "123456";
	private static final SecureRandom SECURE_RANDOM = new SecureRandom();

	/**
	 * Construtor privado para prevenir instanciação.
	 * Esta é uma classe utilitária com apenas métodos estáticos.
	 */
	private EncryptionUtils() {
		throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
	}

	/**
	 * Gera o hash MD5 de uma string.
	 *
	 * <p>Exemplo de uso:</p>
	 * <pre>
	 * String hash = EncryptionUtils.md5("minhaSenha");
	 * // Resultado: "4d186321c1a7f0f354b297e8914ab240"
	 * </pre>
	 *
	 * @param senha a string para gerar o hash (não pode ser null)
	 * @return o hash MD5 em formato hexadecimal (32 caracteres), ou null se a entrada for null
	 * @throws IllegalStateException se o algoritmo MD5 não estiver disponível
	 */
	public static String md5(String senha) {
		if (senha == null) {
			return null;
		}

		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			md.update(senha.getBytes(StandardCharsets.UTF_8));
			byte[] bytes = md.digest();

			StringBuilder s = new StringBuilder(32);
			for (byte b : bytes) {
				int parteAlta = ((b >> 4) & 0xf) << 4;
				int parteBaixa = b & 0xf;
				if (parteAlta == 0) {
					s.append('0');
				}
				s.append(Integer.toHexString(parteAlta | parteBaixa));
			}
			return s.toString();
		} catch (NoSuchAlgorithmException ex) {
			throw new IllegalStateException("Algoritmo MD5 não disponível", ex);
		}
	}

	/**
	 * Gera uma senha aleatória segura com caracteres alfanuméricos.
	 *
	 * <p>A senha gerada contém uma combinação de:</p>
	 * <ul>
	 *   <li>Dígitos: 0-9</li>
	 *   <li>Letras minúsculas: a-z</li>
	 *   <li>Letras maiúsculas: A-Z</li>
	 * </ul>
	 *
	 * <p>Usa {@link SecureRandom} para garantir geração criptograficamente segura.</p>
	 *
	 * <p>Exemplo de uso:</p>
	 * <pre>
	 * String senha = EncryptionUtils.gerarSenha(12);
	 * // Resultado: "aB3dE7fG9hJ2" (exemplo, valor sempre aleatório)
	 * </pre>
	 *
	 * @param len o comprimento da senha (deve ser maior que 0)
	 * @return uma senha aleatória com o comprimento especificado
	 * @throws IllegalArgumentException se len for menor ou igual a 0
	 */
	public static String gerarSenha(int len) {
		if (len <= 0) {
			throw new IllegalArgumentException("Comprimento deve ser maior que 0, recebido: " + len);
		}

		char[] charset = {
			'0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
			'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
			'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z',
			'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
			'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
		};

		char[] senha = new char[len];
		for (int i = 0; i < len; i++) {
			senha[i] = charset[SECURE_RANDOM.nextInt(charset.length)];
		}

		return new String(senha);
	}

	/**
	 * Retorna o hash MD5 da senha padrão do sistema.
	 *
	 * <p>Este método é útil para inicialização de usuários com senha padrão.
	 * A senha padrão é "123456".</p>
	 *
	 * <p><strong>Importante:</strong> Em produção, sempre force o usuário a trocar
	 * a senha padrão no primeiro login.</p>
	 *
	 * @return o hash MD5 da senha padrão "123456"
	 */
	public static String senhaPadraoParaUser() {
		return md5(SENHA_PADRAO);
	}

}
