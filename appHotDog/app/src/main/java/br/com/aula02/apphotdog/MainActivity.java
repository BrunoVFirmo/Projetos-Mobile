package br.com.aula02.apphotdog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etNome;
    RadioGroup rgProteina;
    CheckBox cbKetchup;
    CheckBox cbMostarda;
    CheckBox cbMaionese;
    Switch swMilho;
    Switch swErvilha;
    Switch swQueijo;
    Button btPedido;
    TextView tvSaidaPedido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupView();
        setupListener();
    }

    private void setupListener() {
        btPedido.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String cliente = nomeCliente();
                //String molhos = molhosSelecionados();

                String pedido = cliente;
                tvSaidaPedido.setText(cliente);

                Toast.makeText(MainActivity.this, pedido, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupView() {
        etNome = findViewById(R.id.et_nome);
        rgProteina = findViewById(R.id.rg_proteina);
        cbKetchup = findViewById(R.id.cb_ketchup);
        cbMostarda = findViewById(R.id.cb_mostarda);
        cbMaionese = findViewById(R.id.cb_maionese);
        swMilho = findViewById(R.id.sw_milho);
        swErvilha = findViewById(R.id.sw_ervilha);
        swQueijo = findViewById(R.id.sw_queijo);
        btPedido = findViewById(R.id.bt_pedido);
        tvSaidaPedido = findViewById(R.id.tv_saida_pedido);
    }

    private String nomeCliente(){
        String cliente = etNome.getText().toString();

        if (cliente.isEmpty()){
            cliente = "Não informou o nome";
        }
        return "Cliente: " + cliente;
    }
}