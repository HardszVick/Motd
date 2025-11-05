# 🌟 Plugin de MOTD Rotativo para Minecraft

Este plugin foi desenvolvido com o objetivo de **alterar automaticamente a MOTD** exibida na lista de servidores.  
Ele é ideal para servidores que desejam deixar a apresentação mais dinâmica, chamativa e organizada, sem precisar editar arquivos toda hora.

---

## ✅ Como funciona

1. Coloque o plugin na pasta `plugins/` do seu servidor.
2. Inicie o servidor **uma vez** para que o arquivo de configuração seja criado.
3. Abra o arquivo `config.yml` que será gerado.
4. Defina:
   - As **mensagens de MOTD** que serão exibidas.
   - O **intervalo de tempo** entre cada troca da MOTD.

Após isso, basta reiniciar o servidor e tudo estará funcionando automaticamente.

---

## ⚙️ Configuração

O arquivo `config.yml` terá um formato parecido com:

```yaml
motds:
  title: "First line"
  lists:
    - "§aBem-vindo ao servidor!"
    - "§bEventos todos os dias!"
    - "§eEntre no nosso Discord: discord.gg/seuServidor"
  time: 10 # Tempo em segundos para troca da MOTD
