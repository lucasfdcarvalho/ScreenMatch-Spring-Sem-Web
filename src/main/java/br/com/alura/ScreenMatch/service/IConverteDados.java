package br.com.alura.ScreenMatch.service;

public interface IConverteDados {
    public <T> T obterDados(String json, Class<T> classe);

}
