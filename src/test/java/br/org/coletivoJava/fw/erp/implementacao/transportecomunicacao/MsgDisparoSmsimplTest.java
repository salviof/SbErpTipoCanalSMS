/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package br.org.coletivoJava.fw.erp.implementacao.transportecomunicacao;

import br.org.coletivoJava.fw.erp.implementacao.transportecomunicacao.dados.UsuarioTestesComunicacao;
import com.super_bits.modulosSB.SBCore.ConfigGeral.SBCore;
import com.super_bits.modulosSB.SBCore.modulos.comunicacao.ComoDialogo;
import com.super_bits.modulosSB.SBCore.modulos.comunicacao.ERPTipoCanalComunicacao;
import com.super_bits.modulosSB.SBCore.modulos.comunicacao.FabTipoComunicacao;
import com.super_bits.modulosSB.SBCore.modulos.servicosCore.ErroAcessandoCanalComunicacao;
import org.apache.logging.log4j.LogManager;
import org.coletivojava.fw.api.objetoNativo.log.LogPadraoSB;
import org.coletivojava.fw.api.tratamentoErros.FabErro;
import org.junit.Test;
import testesFW.ConfigCoreJunitPadraoDevLib;
import testesFW.TesteJunitSBPersistencia;

/**
 *
 * @author salvio
 */
public class MsgDisparoSmsimplTest extends TesteJunitSBPersistencia {

    public MsgDisparoSmsimplTest() {
    }

    /**
     * Test of dispararInicioComunicacao method, of class MsgDisparoSmsimpl.
     */
    @Test
    public void testDispararInicioComunicacao() {

        UsuarioTestesComunicacao usuarionotificacao = new UsuarioTestesComunicacao();
        ComoDialogo dialogo = SBCore.getServicoComunicacao().gerarComunicacaoSistema_Usuario(FabTipoComunicacao.NOTIFICAR,
                usuarionotificacao, "Apenas teste", "Mensagem do teste de notificação via email");
        try {
            SBCore.getServicoComunicacao().dispararComunicacao(dialogo, ERPTipoCanalComunicacao.SMS);
        } catch (ErroAcessandoCanalComunicacao ex) {
            SBCore.RelatarErro(FabErro.SOLICITAR_REPARO, "Falha disparando comunicado pelo canal de email", ex);
        }
    }

    @Override
    protected void configAmbienteDesevolvimento() {

        try {
            SBCore.configurar(new ConfigCoreJunitPadraoDevLib(), SBCore.ESTADO_APP.DESENVOLVIMENTO);

        } catch (Throwable t) {
            LogManager.getLogger(LogPadraoSB.class).error("Erro Criando anotações", t);
        }
    }

}
