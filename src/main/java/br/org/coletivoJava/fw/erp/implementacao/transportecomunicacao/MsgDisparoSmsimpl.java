package br.org.coletivoJava.fw.erp.implementacao.transportecomunicacao;

import com.super_bits.modulosSB.SBCore.modulos.erp.ItfServicoLinkDeEntidadesERP;
import br.org.coletivoJava.fw.api.erp.transportecomunicacao.MsgDisparoSmsPadrao;
import com.super_bits.modulosSB.SBCore.modulos.comunicacao.ItfDisparoComunicacao;
import com.super_bits.modulosSB.SBCore.modulos.comunicacao.ComoDialogo;
import com.super_bits.modulosSB.SBCore.integracao.libRestClient.api.erp.repositorioLinkEntidades.RepositorioLinkEntidadesGenerico;
import br.org.coletivoJava.fw.api.erp.transportecomunicacao.MsgDisparoSms;
import br.org.coletivoJava.integracoes.amazonSMS.FabIntegracaoSMS;
import com.super_bits.modulosSB.SBCore.ConfigGeral.CarameloCode;
import com.super_bits.modulosSB.SBCore.UtilGeral.UtilCRCStringTelefone;
import com.super_bits.modulosSB.SBCore.integracao.libRestClient.WS.conexaoWebServiceClient.ItfRespostaWebServiceSimples;
import com.super_bits.modulosSB.SBCore.modulos.Controller.Interfaces.permissoes.ErroDadosDeContatoUsuarioNaoEncontrado;
import com.super_bits.modulosSB.SBCore.modulos.objetos.entidade.contato.ComoContatoHumano;
import java.util.logging.Level;
import java.util.logging.Logger;

@MsgDisparoSms
public class MsgDisparoSmsimpl extends RepositorioLinkEntidadesGenerico
        implements
        com.super_bits.modulosSB.SBCore.modulos.comunicacao.ItfDisparoComunicacao {

    private ComoContatoHumano contato;

    @Override
    public boolean validarDadosDisparo(ComoDialogo comoDialogo) {

        try {
            contato = CarameloCode.getServicoPermissao().getContatoDoUsuario(comoDialogo.getDestinatario().getUsuario());
            if (contato.getTelefonePrincipal() == null || contato.getTelefonePrincipal().isEmpty()) {
                return false;
            }
        } catch (ErroDadosDeContatoUsuarioNaoEncontrado ex) {
            return false;
        }

        return true;
    }

    @Override
    public String dispararInicioComunicacao(
            com.super_bits.modulosSB.SBCore.modulos.comunicacao.ComoDialogo comoDialogo) {
        String telefone = null;
        if (CarameloCode.isEmModoProducao()) {
            telefone = UtilCRCStringTelefone.gerarNumeroTelefoneInternacional(contato.getTelefone());
        } else {
            telefone = "+5531984178550";
        }

        ItfRespostaWebServiceSimples resposta = FabIntegracaoSMS.ENVIAR_MENSAGEM.getAcao(telefone, "Teste 2").getResposta();

        if (!resposta.isSucesso()) {
            return null;
        }
        return "";
    }
}
