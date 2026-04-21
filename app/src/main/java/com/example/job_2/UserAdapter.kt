package com.example.job_2
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.job_2.databinding.ItemListBinding

class UserAdapter(
    private val list: List<User>,
    private val onEdit:(User)-> Unit,
    private val onDelete:(User)-> Unit,
)  : RecyclerView.Adapter<UserAdapter.UserViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserAdapter.UserViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context), parent,false)
          return  UserViewHolder(binding)

    }

    override fun onBindViewHolder(holder: UserAdapter.UserViewHolder, position: Int) {
      val user = list[position]
        holder.binding.name.text = user.name
        holder.binding.address.text = user.address
        holder.binding.phone.text = user.phone
        holder.binding.editBtn.setOnClickListener {
            onEdit(user)
        }
        holder.binding.deleteBtn.setOnClickListener {
            onDelete(user)
        }

    }

    override fun getItemCount(): Int = list.size
   inner class UserViewHolder (val binding: ItemListBinding): RecyclerView.ViewHolder(binding.root)
}