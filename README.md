<div align="center">

# **Eriky Lima Santos**  
📧 *eriky.lima@academico.ifpb.edu.br*

</div>

# 📱 **SmartList**
### *Aplicativo moderno para gerenciamento de listas de compras*

O **SmartList** foi criado com o objetivo de tornar o processo de criar, organizar e gerenciar listas de compras **mais rápido, simples e agradável**.  
Com uma interface moderna construída em **Jetpack Compose**, o app oferece uma experiência fluida com **animações suaves**, visual minimalista e um design elegante baseado em **tons laranja-terrosos**.

---

## ✨ **Destaques**
- 🧡 UI moderna com **Jetpack Compose**  
- ⚡ Experiência fluida, rápida e responsiva  
- 🎨 Design elegante com tema próprio  
- 📂 Arquitetura limpa (UI / Domain / Data)  
- 🧪 Projeto escalável, organizado e fácil de manter  
- 🧱 Forte isolamento entre camadas  
- 🔄 Atualizações de dados reativas com Flow  
- 📦 Armazenamento local com Room  

---

# 🏛️ **Arquitetura**
O SmartList segue princípios de **Clean Architecture**, garantindo evolução fácil e código desacoplado.

### **Camadas**

#### **UI (Interface)**
- Construída totalmente com **Jetpack Compose**
- Gerenciada por **ViewModels** seguindo MVVM  
- Uso de **State Hoisting** para estados previsíveis e sem duplicação  
- Telas animadas e navegação fluida usando **Navigation Compose**

#### **Domain**
- Regras de negócio puras e independentes  
- UseCases isolados  
- Livre de dependências do Android  
- Totalmente testável  

#### **Data**
- Repositórios concretos  
- Persistência local com **Room**  
- Fluxos contínuos usando **Flow**  
- Integração com injeção de dependência via **Hilt**

---

# 🧰 **Tecnologias Utilizadas**

### **🟧 Kotlin**
Linguagem moderna da Google, segura, expressiva e perfeita para Android.

### **🎨 Jetpack Compose**
Framework declarativo que:
- reduz drasticamente o código de UI  
- facilita evolução visual  
- simplifica animações  
- melhora produtividade  

### **🔄 Coroutines + Flow**
- Programação assíncrona eficiente  
- Evita travamentos na UI  
- Fluxos reativos para atualizar listas e banco de dados automaticamente  

### **🗃️ Room**
- Banco de dados local  
- Consultas reativas integradas ao Flow  
- Mapeamento simples e seguro de entidades  

### **🧷 Hilt (Dagger)**
- Injeção de dependência organizada  
- Ciclo de vida automático  
- Testabilidade aprimorada  
- Evita acoplamento desnecessário  

### **🧭 Navigation Compose**
- Navegação declarativa  
- Transições suaves  
- Rotas simples e organizadas  

---

# 📐 **Padrões e Boas Práticas**
- **MVVM** – separação nítida entre UI e lógica  
- **State Hoisting** – estados confiáveis no Compose  
- **Clean Architecture** – domínio isolado e testável  
- **Modularização por features** – evolução independente e organizada  

---

# 🚀 **Objetivo do Projeto**
Criar um aplicativo que transforme uma tarefa rotineira em algo **rápido, intuitivo e visualmente agradável**, unindo tecnologia moderna, boas práticas, performance e um design elegante.

