# 🚀 Marciano App — Android

Aplicativo Android baseado no código Kotlin do Robô Marciano.

## 📁 Estrutura do Projeto

```
MarcianoApp/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/marcianoapp/
│       │   ├── Marciano.kt          ← Toda a lógica do robô (do Main.kt)
│       │   ├── MainActivity.kt      ← Tela principal (entrada de mensagem)
│       │   └── RespostaActivity.kt  ← Tela de resposta
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml
│           │   └── activity_resposta.xml
│           ├── drawable/
│           │   ├── ic_robo_basico.xml
│           │   ├── ic_robo_avancado.xml
│           │   └── ic_robo_premium.xml
│           ├── anim/
│           │   ├── bounce.xml
│           │   └── fade_in.xml
│           └── values/
│               ├── colors.xml
│               ├── strings.xml
│               └── themes.xml
├── build.gradle
└── settings.gradle
```

## 🤖 Lógica dos Robôs (fiel ao Main.kt)

| Robô              | Comportamento                                               |
|-------------------|-------------------------------------------------------------|
| **Marciano**      | Responde com base em: pergunta, grito, "eu", ou outro       |
| **MarcianoAvançado** | Suporta operações: `some 10 5`, `divida 8 2`, etc.       |
| **MarcianoPremium**  | Tudo do básico + reage ao "agir" com ação especial       |

### Regras de resposta do Marciano básico:
- Frase vazia → `"Não me incomode"`
- Pergunta + GRITO → `"Relaxa, eu sei o que estou fazendo!"`
- Pergunta → `"Certamente"`
- GRITO → `"Opa! Calma aí!"`
- Contém "eu" → `"A responsabilidade é sua"`
- Qualquer outra → `"Tudo bem, como quiser"`

### MarcianoAvançado — formato de entrada:
```
some 10 5       → "Essa eu sei: 15.0"
divida 8 2      → "Essa eu sei: 4.0"
multiplique 3 4 → "Essa eu sei: 12.0"
subtraia 9 3    → "Essa eu sei: 6.0"
divida 5 0      → "Não posso dividir por zero!"
```

## 📱 Fluxo de Telas

```
[MainActivity]
  ↓ Seleciona tipo de robô (RadioGroup)
  ↓ Digita mensagem (EditText)
  ↓ Toca "Enviar" (Button)
  ↓
[RespostaActivity]
  ↓ Mostra mensagem enviada
  ↓ Mostra resposta do robô (TextView com animação)
  ↓ Toca "Nova Pergunta" ou botão Voltar Android
  ↓
[MainActivity] ← campo limpo automaticamente (onResume)
```

## 🛠️ Como abrir no Android Studio

1. Abra o Android Studio
2. **File → Open** → selecione a pasta `MarcianoApp/`
3. Aguarde o Gradle sync
4. Conecte um dispositivo ou inicie um emulador (API 24+)
5. Clique em **▶ Run**

## 🎨 Tema Visual

- **Fundo:** Azul espacial escuro `#0D0D1A`
- **Cor principal:** Verde alienígena `#39FF14`
- **Acento:** Roxo espacial `#7B2FBE`
- **Premium:** Dourado `#FFD700`
- Cada tipo de robô tem seu próprio SVG ilustrado

