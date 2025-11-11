package br.com.jvlabs.utils;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

import static org.junit.Assert.*;

/**
 * Testes para {@link EncryptionUtils}.
 *
 * <p>Esta classe testa todos os métodos da classe EncryptionUtils,
 * incluindo casos de sucesso, casos de erro e edge cases.</p>
 *
 * @author JV Labs
 * @version 0.0.1
 */
public class EncryptionUtilsTest {

	// ==================== Testes do método md5() ====================

	@Test
	public void testMd5_senhaSimples() {
		String resultado = EncryptionUtils.md5("123456");
		assertEquals("Hash MD5 de '123456' deve ser correto",
			"e10adc3949ba59abbe56e057f20f883e", resultado);
		assertEquals("Hash MD5 deve ter 32 caracteres", 32, resultado.length());
	}

	@Test
	public void testMd5_senhaVazia() {
		String resultado = EncryptionUtils.md5("");
		assertEquals("Hash MD5 de string vazia deve ser correto",
			"d41d8cd98f00b204e9800998ecf8427e", resultado);
		assertEquals("Hash MD5 deve ter 32 caracteres", 32, resultado.length());
	}

	@Test
	public void testMd5_senhaNull() {
		String resultado = EncryptionUtils.md5(null);
		assertNull("Hash MD5 de null deve retornar null", resultado);
	}

	@Test
	public void testMd5_senhaComEspacos() {
		String resultado = EncryptionUtils.md5("minha senha");
		assertNotNull("Hash MD5 não deve ser null", resultado);
		assertEquals("Hash MD5 deve ter 32 caracteres", 32, resultado.length());
		// Verifica se é hexadecimal válido
		assertTrue("Hash deve conter apenas caracteres hexadecimais",
			resultado.matches("[0-9a-f]{32}"));
	}

	@Test
	public void testMd5_senhaComCaracteresEspeciais() {
		String resultado = EncryptionUtils.md5("!@#$%^&*()_+-=[]{}|;:',.<>?/");
		assertNotNull("Hash MD5 não deve ser null", resultado);
		assertEquals("Hash MD5 deve ter 32 caracteres", 32, resultado.length());
		assertTrue("Hash deve conter apenas caracteres hexadecimais",
			resultado.matches("[0-9a-f]{32}"));
	}

	@Test
	public void testMd5_senhaComUnicode() {
		String resultado = EncryptionUtils.md5("senha_çãõáéíóú_日本語");
		assertNotNull("Hash MD5 não deve ser null", resultado);
		assertEquals("Hash MD5 deve ter 32 caracteres", 32, resultado.length());
		assertTrue("Hash deve conter apenas caracteres hexadecimais",
			resultado.matches("[0-9a-f]{32}"));
	}

	@Test
	public void testMd5_senhaLonga() {
		StringBuilder senhaLonga = new StringBuilder();
		for (int i = 0; i < 1000; i++) {
			senhaLonga.append("a");
		}
		String resultado = EncryptionUtils.md5(senhaLonga.toString());
		assertNotNull("Hash MD5 não deve ser null", resultado);
		assertEquals("Hash MD5 deve ter 32 caracteres", 32, resultado.length());
	}

	@Test
	public void testMd5_consistencia() {
		String senha = "minhaSenhaSecreta";
		String hash1 = EncryptionUtils.md5(senha);
		String hash2 = EncryptionUtils.md5(senha);
		String hash3 = EncryptionUtils.md5(senha);

		assertEquals("Hash MD5 deve ser consistente", hash1, hash2);
		assertEquals("Hash MD5 deve ser consistente", hash1, hash3);
	}

	@Test
	public void testMd5_senhasDiferentesGeramHashesDiferentes() {
		String hash1 = EncryptionUtils.md5("senha1");
		String hash2 = EncryptionUtils.md5("senha2");

		assertNotEquals("Senhas diferentes devem gerar hashes diferentes", hash1, hash2);
	}

	// ==================== Testes do método gerarSenha() ====================

	@Test
	public void testGerarSenha_comprimentoCorreto() {
		String senha8 = EncryptionUtils.gerarSenha(8);
		assertEquals("Senha deve ter 8 caracteres", 8, senha8.length());

		String senha16 = EncryptionUtils.gerarSenha(16);
		assertEquals("Senha deve ter 16 caracteres", 16, senha16.length());

		String senha32 = EncryptionUtils.gerarSenha(32);
		assertEquals("Senha deve ter 32 caracteres", 32, senha32.length());
	}

	@Test
	public void testGerarSenha_comprimento1() {
		String senha = EncryptionUtils.gerarSenha(1);
		assertEquals("Senha deve ter 1 caractere", 1, senha.length());
	}

	@Test(expected = IllegalArgumentException.class)
	public void testGerarSenha_comprimentoZero() {
		EncryptionUtils.gerarSenha(0);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testGerarSenha_comprimentoNegativo() {
		EncryptionUtils.gerarSenha(-5);
	}

	@Test
	public void testGerarSenha_apenasCaracteresValidos() {
		String senha = EncryptionUtils.gerarSenha(100);
		Pattern pattern = Pattern.compile("^[0-9a-zA-Z]+$");

		assertTrue("Senha deve conter apenas caracteres alfanuméricos",
			pattern.matcher(senha).matches());
	}

	@Test
	public void testGerarSenha_aleatoriedade() {
		String senha1 = EncryptionUtils.gerarSenha(20);
		String senha2 = EncryptionUtils.gerarSenha(20);
		String senha3 = EncryptionUtils.gerarSenha(20);

		// É extremamente improvável que três senhas de 20 caracteres sejam iguais
		assertNotEquals("Senhas geradas devem ser diferentes", senha1, senha2);
		assertNotEquals("Senhas geradas devem ser diferentes", senha1, senha3);
		assertNotEquals("Senhas geradas devem ser diferentes", senha2, senha3);
	}

	@Test
	public void testGerarSenha_distribuicaoDeCaracteres() {
		// Gera uma senha longa para verificar se todos os tipos de caracteres estão presentes
		String senhaLonga = EncryptionUtils.gerarSenha(1000);

		boolean temDigito = senhaLonga.matches(".*[0-9].*");
		boolean temMinuscula = senhaLonga.matches(".*[a-z].*");
		boolean temMaiuscula = senhaLonga.matches(".*[A-Z].*");

		assertTrue("Senha deve conter pelo menos um dígito", temDigito);
		assertTrue("Senha deve conter pelo menos uma letra minúscula", temMinuscula);
		assertTrue("Senha deve conter pelo menos uma letra maiúscula", temMaiuscula);
	}

	@Test
	public void testGerarSenha_unicidadeEmMuitasGeracoes() {
		Set<String> senhasGeradas = new HashSet<String>();
		int quantidade = 100;

		for (int i = 0; i < quantidade; i++) {
			senhasGeradas.add(EncryptionUtils.gerarSenha(12));
		}

		// Deve ter gerado 100 senhas únicas (ou muito próximo disso)
		assertTrue("Deve gerar senhas únicas",
			senhasGeradas.size() >= quantidade * 0.99); // 99% de unicidade
	}

	@Test
	public void testGerarSenha_comprimentosVariados() {
		for (int len = 1; len <= 100; len += 10) {
			String senha = EncryptionUtils.gerarSenha(len);
			assertEquals("Senha deve ter o comprimento especificado", len, senha.length());
		}
	}

	// ==================== Testes do método senhaPadraoParaUser() ====================

	@Test
	public void testSenhaPadraoParaUser_valorCorreto() {
		String hashEsperado = EncryptionUtils.md5("123456");
		String hashObtido = EncryptionUtils.senhaPadraoParaUser();

		assertEquals("Senha padrão deve retornar hash MD5 de '123456'",
			hashEsperado, hashObtido);
	}

	@Test
	public void testSenhaPadraoParaUser_consistencia() {
		String hash1 = EncryptionUtils.senhaPadraoParaUser();
		String hash2 = EncryptionUtils.senhaPadraoParaUser();
		String hash3 = EncryptionUtils.senhaPadraoParaUser();

		assertEquals("Senha padrão deve ser consistente", hash1, hash2);
		assertEquals("Senha padrão deve ser consistente", hash1, hash3);
	}

	@Test
	public void testSenhaPadraoParaUser_naoNull() {
		String resultado = EncryptionUtils.senhaPadraoParaUser();
		assertNotNull("Senha padrão não deve ser null", resultado);
	}

	@Test
	public void testSenhaPadraoParaUser_formatoMd5() {
		String resultado = EncryptionUtils.senhaPadraoParaUser();
		assertEquals("Deve ter 32 caracteres", 32, resultado.length());
		assertTrue("Deve ser hexadecimal válido",
			resultado.matches("[0-9a-f]{32}"));
	}

	// ==================== Testes de construtor privado ====================

	@Test
	public void testConstrutorPrivado() throws Exception {
		// Testa se o construtor privado lança exceção quando invocado via reflexão
		java.lang.reflect.Constructor<EncryptionUtils> constructor =
			EncryptionUtils.class.getDeclaredConstructor();
		constructor.setAccessible(true);

		try {
			constructor.newInstance();
			fail("Deveria ter lançado UnsupportedOperationException");
		} catch (java.lang.reflect.InvocationTargetException e) {
			// A exceção é encapsulada em InvocationTargetException
			assertTrue("Causa deve ser UnsupportedOperationException",
				e.getCause() instanceof UnsupportedOperationException);
			assertEquals("Mensagem deve estar correta",
				"Classe utilitária não pode ser instanciada",
				e.getCause().getMessage());
		}
	}

	// ==================== Testes de integração ====================

	@Test
	public void testIntegracao_gerarSenhaECalcularMd5() {
		String senhaGerada = EncryptionUtils.gerarSenha(16);
		String hashMd5 = EncryptionUtils.md5(senhaGerada);

		assertNotNull("Senha gerada não deve ser null", senhaGerada);
		assertNotNull("Hash MD5 não deve ser null", hashMd5);
		assertEquals("Hash MD5 deve ter 32 caracteres", 32, hashMd5.length());
	}

	@Test
	public void testIntegracao_cenarioRealCadastroUsuario() {
		// Simula um cenário real de cadastro de usuário

		// 1. Gera uma senha temporária
		String senhaTemporaria = EncryptionUtils.gerarSenha(12);
		assertNotNull(senhaTemporaria);
		assertEquals(12, senhaTemporaria.length());

		// 2. Calcula o hash para armazenar no banco
		String hashParaBanco = EncryptionUtils.md5(senhaTemporaria);
		assertNotNull(hashParaBanco);
		assertEquals(32, hashParaBanco.length());

		// 3. Simula validação: usuário digita a senha e compara o hash
		String hashDigitado = EncryptionUtils.md5(senhaTemporaria);
		assertEquals("Hashes devem ser iguais para autenticação",
			hashParaBanco, hashDigitado);
	}

	@Test
	public void testIntegracao_cenarioUsuarioComSenhaPadrao() {
		// Simula criação de usuário com senha padrão
		String hashSenhaPadrao = EncryptionUtils.senhaPadraoParaUser();

		// Simula login do usuário com a senha padrão "123456"
		String hashLoginTentativa = EncryptionUtils.md5("123456");

		assertEquals("Login com senha padrão deve funcionar",
			hashSenhaPadrao, hashLoginTentativa);
	}
}
